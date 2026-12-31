package p088u3;

import B2.d;
import K3.i;
import h3.c;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p095w1.g;
import p097w3.h;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z implements c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f8794k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ d f8795l;

    public /* synthetic */ z(d dVar, int i4) {
        this.f8794k = i4;
        this.f8795l = dVar;
    }

    @Override // h3.c
    public final void V(Object obj) {
        switch (this.f8794k) {
            case 0:
                Function1 function1 = (Function1) this.f8795l.f169l;
                if (!(obj instanceof List)) {
                    function1.invoke(new F(g.e(new C0342a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsPrompt'.", ""))));
                } else {
                    List list = (List) obj;
                    if (list.size() <= 1) {
                        function1.invoke(new F((String) list.get(0)));
                    } else {
                        Object obj2 = list.get(0);
                        i.c(obj2, "null cannot be cast to non-null type kotlin.String");
                        Object obj3 = list.get(1);
                        i.c(obj3, "null cannot be cast to non-null type kotlin.String");
                        function1.invoke(new F(g.e(new C0342a((String) obj2, (String) obj3, (String) list.get(2)))));
                    }
                }
                break;
            case 1:
                Function1 function2 = (Function1) this.f8795l.f169l;
                if (!(obj instanceof List)) {
                    function2.invoke(new F(g.e(new C0342a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsAlert'.", ""))));
                } else {
                    List list2 = (List) obj;
                    if (list2.size() <= 1) {
                        function2.invoke(new F(h.f9088a));
                    } else {
                        Object obj4 = list2.get(0);
                        i.c(obj4, "null cannot be cast to non-null type kotlin.String");
                        Object obj5 = list2.get(1);
                        i.c(obj5, "null cannot be cast to non-null type kotlin.String");
                        function2.invoke(new F(g.e(new C0342a((String) obj4, (String) obj5, (String) list2.get(2)))));
                    }
                }
                break;
            case 2:
                Function1 function3 = (Function1) this.f8795l.f169l;
                if (!(obj instanceof List)) {
                    function3.invoke(new F(g.e(new C0342a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onShowFileChooser'.", ""))));
                } else {
                    List list3 = (List) obj;
                    if (list3.size() > 1) {
                        Object obj6 = list3.get(0);
                        i.c(obj6, "null cannot be cast to non-null type kotlin.String");
                        Object obj7 = list3.get(1);
                        i.c(obj7, "null cannot be cast to non-null type kotlin.String");
                        function3.invoke(new F(g.e(new C0342a((String) obj6, (String) obj7, (String) list3.get(2)))));
                    } else if (list3.get(0) != null) {
                        Object obj8 = list3.get(0);
                        i.c(obj8, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                        function3.invoke(new F((List) obj8));
                    } else {
                        function3.invoke(new F(g.e(new C0342a("null-error", "Flutter api returned null value for non-null return value.", ""))));
                    }
                }
                break;
            default:
                Function1 function4 = (Function1) this.f8795l.f169l;
                if (!(obj instanceof List)) {
                    function4.invoke(new F(g.e(new C0342a("channel-error", "Unable to establish connection on channel: 'dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsConfirm'.", ""))));
                } else {
                    List list4 = (List) obj;
                    if (list4.size() > 1) {
                        Object obj9 = list4.get(0);
                        i.c(obj9, "null cannot be cast to non-null type kotlin.String");
                        Object obj10 = list4.get(1);
                        i.c(obj10, "null cannot be cast to non-null type kotlin.String");
                        function4.invoke(new F(g.e(new C0342a((String) obj9, (String) obj10, (String) list4.get(2)))));
                    } else if (list4.get(0) != null) {
                        Object obj11 = list4.get(0);
                        i.c(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                        function4.invoke(new F((Boolean) obj11));
                    } else {
                        function4.invoke(new F(g.e(new C0342a("null-error", "Flutter api returned null value for non-null return value.", ""))));
                    }
                }
                break;
        }
    }
}
