package io.sentry.util;

/* JADX INFO: loaded from: classes.dex */
public final class Pair<A, B> {
    private final A first;
    private final B second;

    public Pair(A a4, B b5) {
        this.first = a4;
        this.second = b5;
    }

    public A getFirst() {
        return this.first;
    }

    public B getSecond() {
        return this.second;
    }
}
