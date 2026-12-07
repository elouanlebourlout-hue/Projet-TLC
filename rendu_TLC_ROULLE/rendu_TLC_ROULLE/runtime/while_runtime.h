#ifndef WHILE_RUNTIME_H
#define WHILE_RUNTIME_H

#include <stdio.h>

typedef enum {
    WNODE_NIL = 0,
    WNODE_SYM = 1,
    WNODE_CONS = 2
} WNodeKind;

typedef struct WNode {
    WNodeKind kind;
    union {
        const char *sym;
        struct {
            struct WNode *left;
            struct WNode *right;
        } cons;
    } data;
} WNode;

void   w_runtime_init(void);
void   w_runtime_destroy(void);

WNode *w_nil(void);
WNode *w_sym(const char *name);
WNode *w_cons(WNode *left, WNode *right);

WNode *w_hd(WNode *node);
WNode *w_tl(WNode *node);
WNode *w_eq(WNode *a, WNode *b);

int    w_to_bool(WNode *node);
long   w_to_int(WNode *node);
WNode *w_from_int(long n);
void   w_print_string(WNode *node, FILE *out);

WNode *w_parse_arg(const char *arg);
void   w_pretty_print(WNode *node, FILE *out);

#endif /* WHILE_RUNTIME_H */
