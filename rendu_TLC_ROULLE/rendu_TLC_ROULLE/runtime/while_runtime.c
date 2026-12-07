#include "while_runtime.h"

#include <ctype.h>
#include <stdlib.h>
#include <string.h>

#define ARENA_BLOCK_SIZE (64 * 1024)

typedef struct ArenaBlock {
    struct ArenaBlock *next;
    size_t used;
    size_t capacity;
    unsigned char data[];
} ArenaBlock;

static ArenaBlock *g_arena_head = NULL;
static WNode g_nil_node = { WNODE_NIL, { .sym = NULL } };

static void *arena_alloc(size_t size) {
    size = (size + 7u) & ~7u;
    if (!g_arena_head || g_arena_head->used + size > g_arena_head->capacity) {
        size_t cap = size > ARENA_BLOCK_SIZE ? size : ARENA_BLOCK_SIZE;
        ArenaBlock *blk = (ArenaBlock *)malloc(sizeof(ArenaBlock) + cap);
        if (!blk) {
            fprintf(stderr, "Erreur fatale runtime While : memoire insuffisante.\n");
            exit(1);
        }
        blk->next = g_arena_head;
        blk->used = 0;
        blk->capacity = cap;
        g_arena_head = blk;
    }
    void *ptr = g_arena_head->data + g_arena_head->used;
    g_arena_head->used += size;
    return ptr;
}

static char *arena_strdup(const char *s, size_t len) {
    char *copy = (char *)arena_alloc(len + 1);
    memcpy(copy, s, len);
    copy[len] = '\0';
    return copy;
}

void w_runtime_init(void) {
    g_arena_head = NULL;
}

void w_runtime_destroy(void) {
    ArenaBlock *cur = g_arena_head;
    while (cur) {
        ArenaBlock *next = cur->next;
        free(cur);
        cur = next;
    }
    g_arena_head = NULL;
}

WNode *w_nil(void) {
    return &g_nil_node;
}

WNode *w_sym(const char *name) {
    WNode *n = (WNode *)arena_alloc(sizeof(WNode));
    n->kind = WNODE_SYM;
    n->data.sym = arena_strdup(name, strlen(name));
    return n;
}

WNode *w_cons(WNode *left, WNode *right) {
    WNode *n = (WNode *)arena_alloc(sizeof(WNode));
    n->kind = WNODE_CONS;
    n->data.cons.left = left ? left : w_nil();
    n->data.cons.right = right ? right : w_nil();
    return n;
}

WNode *w_hd(WNode *node) {
    if (node && node->kind == WNODE_CONS) {
        return node->data.cons.left;
    }
    return w_nil();
}

WNode *w_tl(WNode *node) {
    if (node && node->kind == WNODE_CONS) {
        return node->data.cons.right;
    }
    return w_nil();
}

static int eq_bool(WNode *a, WNode *b) {
    if (a == b) return 1;
    if (!a) a = w_nil();
    if (!b) b = w_nil();
    if (a->kind != b->kind) return 0;
    switch (a->kind) {
        case WNODE_NIL:
            return 1;
        case WNODE_SYM:
            return strcmp(a->data.sym, b->data.sym) == 0;
        case WNODE_CONS:
            return eq_bool(a->data.cons.left, b->data.cons.left)
                && eq_bool(a->data.cons.right, b->data.cons.right);
    }
    return 0;
}

WNode *w_eq(WNode *a, WNode *b) {
    return eq_bool(a, b) ? w_cons(w_nil(), w_nil()) : w_nil();
}

int w_to_bool(WNode *node) {
    return (node && node->kind == WNODE_CONS) ? 1 : 0;
}

long w_to_int(WNode *node) {
    long count = 0;
    while (node && node->kind == WNODE_CONS) {
        count++;
        node = node->data.cons.right;
    }
    return count;
}

WNode *w_from_int(long n) {
    WNode *acc = w_nil();
    for (long i = 0; i < n; i++) {
        acc = w_cons(w_nil(), acc);
    }
    return acc;
}

void w_print_string(WNode *node, FILE *out) {
    if (!node || node->kind == WNODE_NIL) {
        return;
    }
    if (node->kind == WNODE_SYM) {
        fputs(node->data.sym, out);
        return;
    }
    w_print_string(node->data.cons.left, out);
    w_print_string(node->data.cons.right, out);
}

typedef struct {
    const char *src;
    size_t pos;
} Parser;

static void skip_ws(Parser *p) {
    while (p->src[p->pos] && isspace((unsigned char)p->src[p->pos])) {
        p->pos++;
    }
}

static void parse_error(const Parser *p, const char *msg) {
    fprintf(stderr, "Erreur d'argument CLI (position %zu dans \"%s\") : %s\n",
            p->pos, p->src, msg);
    exit(1);
}

static WNode *parse_tree(Parser *p);

static WNode *parse_expr_list(Parser *p, int is_list) {
    size_t cap = 8;
    size_t len = 0;
    WNode **items = (WNode **)malloc(cap * sizeof(WNode *));
    if (!items) {
        fprintf(stderr, "Erreur fatale : memoire insuffisante.\n");
        exit(1);
    }

    skip_ws(p);
    while (p->src[p->pos] && p->src[p->pos] != ')') {
        if (len == cap) {
            cap *= 2;
            WNode **tmp = (WNode **)realloc(items, cap * sizeof(WNode *));
            if (!tmp) { free(items); exit(1); }
            items = tmp;
        }
        items[len++] = parse_tree(p);
        skip_ws(p);
    }

    if (p->src[p->pos] != ')') {
        free(items);
        parse_error(p, "parenthese fermante ')' attendue.");
    }
    p->pos++;

    WNode *res = w_nil();
    if (is_list) {
        for (size_t i = len; i > 0; i--) {
            res = w_cons(items[i - 1], res);
        }
    } else {
        if (len == 0) {
            res = w_nil();
        } else if (len == 1) {
            res = items[0];
        } else {
            res = items[len - 1];
            for (size_t i = len - 1; i > 0; i--) {
                res = w_cons(items[i - 1], res);
            }
        }
    }
    free(items);
    return res;
}

static WNode *parse_tree(Parser *p) {
    skip_ws(p);
    char c = p->src[p->pos];
    if (c == '\0') {
        parse_error(p, "fin d'argument inattendue.");
    }
    if (c == '(') {
        p->pos++;
        skip_ws(p);
        size_t start = p->pos;
        while (p->src[p->pos] && isalpha((unsigned char)p->src[p->pos])) {
            p->pos++;
        }
        size_t len = p->pos - start;
        if (len == 4 && strncmp(p->src + start, "cons", 4) == 0) {
            return parse_expr_list(p, 0);
        }
        if (len == 4 && strncmp(p->src + start, "list", 4) == 0) {
            return parse_expr_list(p, 1);
        }
        parse_error(p, "'cons' ou 'list' attendu apres '('.");
    }
    if (isdigit((unsigned char)c)) {
        long val = 0;
        while (isdigit((unsigned char)p->src[p->pos])) {
            val = val * 10 + (p->src[p->pos] - '0');
            p->pos++;
        }
        return w_from_int(val);
    }
    if (islower((unsigned char)c)) {
        size_t start = p->pos;
        p->pos++;
        while (isalnum((unsigned char)p->src[p->pos])) {
            p->pos++;
        }
        if (p->src[p->pos] == '!' || p->src[p->pos] == '?') {
            p->pos++;
        }
        size_t len = p->pos - start;
        if (len == 3 && strncmp(p->src + start, "nil", 3) == 0) {
            return w_nil();
        }
        char *sym = arena_strdup(p->src + start, len);
        WNode *n = (WNode *)arena_alloc(sizeof(WNode));
        n->kind = WNODE_SYM;
        n->data.sym = sym;
        return n;
    }
    parse_error(p, "jeton invalide (entier, nil, symbole ou '(cons ...)' attendu).");
    return w_nil();
}

WNode *w_parse_arg(const char *arg) {
    Parser p = { arg, 0 };
    WNode *tree = parse_tree(&p);
    skip_ws(&p);
    if (p.src[p.pos] != '\0') {
        parse_error(&p, "caracteres inattendus en fin d'argument.");
    }
    return tree;
}

void w_pretty_print(WNode *node, FILE *out) {
    if (!node || node->kind == WNODE_NIL) {
        fputs("nil", out);
        return;
    }
    if (node->kind == WNODE_SYM) {
        fputs(node->data.sym, out);
        return;
    }
    WNode *left = node->data.cons.left;
    WNode *right = node->data.cons.right;
    if (left && left->kind == WNODE_SYM) {
        if (strcmp(left->data.sym, "int") == 0) {
            fprintf(out, "%ld", w_to_int(right));
            return;
        }
        if (strcmp(left->data.sym, "bool") == 0) {
            fputs(w_to_bool(right) ? "true" : "false", out);
            return;
        }
        if (strcmp(left->data.sym, "string") == 0) {
            w_print_string(right, out);
            return;
        }
    }
    fputs("(cons ", out);
    w_pretty_print(left, out);
    fputc(' ', out);
    w_pretty_print(right, out);
    fputc(')', out);
}
