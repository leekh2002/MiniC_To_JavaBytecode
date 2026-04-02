
void fun1(int a[], int b) {
    a[5] = b + b;
    b = a[9] + a[10];
    if (b > 0) {
        ++b;
        return;
    } else {
        --b;
    }
    return;
}

int fun2(int x) {
    if (x > 0) {
        return x;
    } else {
        return -x;
    }
    return;
}

void main() {
    int x = 1;
    int k[10];
    x = fun1(k,3);
    k[0] = x;
    x = k[6];
    print(fun1(k,3));
    while (x == 1 and x != 0 or x > 0) {
        x = x - 1;
    }
}