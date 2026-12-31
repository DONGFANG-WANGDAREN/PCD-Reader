package u1;

import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public final class n implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f8656a;

    public /* synthetic */ n(Object obj) {
        this.f8656a = obj;
    }

    @Override // u1.m
    public String[] a() {
        return ((WebViewProviderFactoryBoundaryInterface) this.f8656a).getSupportedFeatures();
    }

    @Override // u1.m
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) d4.a.b(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f8656a).getStatics());
    }

    @Override // u1.m
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) d4.a.b(WebkitToCompatConverterBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f8656a).getWebkitToCompatConverter());
    }
}
