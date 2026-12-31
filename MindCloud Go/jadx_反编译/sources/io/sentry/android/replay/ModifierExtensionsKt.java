package io.sentry.android.replay;

import K3.i;
import K3.j;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.jvm.functions.Function1;
import p097w3.h;

/* JADX INFO: loaded from: classes.dex */
public final class ModifierExtensionsKt {

    /* JADX INFO: renamed from: io.sentry.android.replay.ModifierExtensionsKt$sentryReplayMask$1, reason: invalid class name */
    public static final class AnonymousClass1 extends j implements Function1 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((SemanticsPropertyReceiver) obj);
            return h.f9088a;
        }

        public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
            i.e(semanticsPropertyReceiver, "$this$semantics");
            semanticsPropertyReceiver.set(SentryReplayModifiers.INSTANCE.getSentryPrivacy(), "mask");
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.ModifierExtensionsKt$sentryReplayUnmask$1, reason: invalid class name and case insensitive filesystem */
    public static final class C02231 extends j implements Function1 {
        public static final C02231 INSTANCE = new C02231();

        public C02231() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((SemanticsPropertyReceiver) obj);
            return h.f9088a;
        }

        public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
            i.e(semanticsPropertyReceiver, "$this$semantics");
            semanticsPropertyReceiver.set(SentryReplayModifiers.INSTANCE.getSentryPrivacy(), "unmask");
        }
    }

    public static final Modifier sentryReplayMask(Modifier modifier) {
        i.e(modifier, "<this>");
        return SemanticsModifierKt.semantics$default(modifier, false, AnonymousClass1.INSTANCE, 1, (Object) null);
    }

    public static final Modifier sentryReplayUnmask(Modifier modifier) {
        i.e(modifier, "<this>");
        return SemanticsModifierKt.semantics$default(modifier, false, C02231.INSTANCE, 1, (Object) null);
    }
}
