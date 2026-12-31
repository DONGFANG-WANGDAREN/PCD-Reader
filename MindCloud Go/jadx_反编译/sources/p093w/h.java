package p093w;

import B.l;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import p089v.e;
import p089v.f;

/* JADX INFO: loaded from: classes.dex */
public class h extends j {
    public static Font m(FontFamily fontFamily, int i4) {
        FontStyle fontStyle = new FontStyle((i4 & 1) != 0 ? 700 : 400, (i4 & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int iP = p(fontStyle, font.getStyle());
        for (int i5 = 1; i5 < fontFamily.getSize(); i5++) {
            Font font2 = fontFamily.getFont(i5);
            int iP2 = p(fontStyle, font2.getStyle());
            if (iP2 < iP) {
                font = font2;
                iP = iP2;
            }
        }
        return font;
    }

    public static int p(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // p093w.j
    public final Typeface e(Context context, e eVar, Resources resources, int i4) {
        try {
            FontFamily.Builder builder = null;
            for (f fVar : eVar.f8805a) {
                try {
                    Font fontBuild = new Font.Builder(resources, fVar.f8810f).setWeight(fVar.f8807b).setSlant(fVar.f8808c ? 1 : 0).setTtcIndex(fVar.f8809e).setFontVariationSettings(fVar.d).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(fontBuild);
                    } else {
                        builder.addFont(fontBuild);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(m(fontFamilyBuild, i4).getStyle()).build();
        } catch (Exception e5) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e5);
            return null;
        }
    }

    @Override // p093w.j
    public final Typeface f(Context context, l[] lVarArr, int i4) {
        try {
            FontFamily fontFamilyN = n(lVarArr, context.getContentResolver());
            if (fontFamilyN == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(fontFamilyN).setStyle(m(fontFamilyN, i4).getStyle()).build();
        } catch (Exception e5) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e5);
            return null;
        }
    }

    @Override // p093w.j
    public final Typeface g(Context context, List list, int i4) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily fontFamilyN = n((l[]) list.get(0), contentResolver);
            if (fontFamilyN == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyN);
            for (int i5 = 1; i5 < list.size(); i5++) {
                FontFamily fontFamilyN2 = n((l[]) list.get(i5), contentResolver);
                if (fontFamilyN2 != null) {
                    customFallbackBuilder.addCustomFallback(fontFamilyN2);
                }
            }
            return customFallbackBuilder.setStyle(m(fontFamilyN, i4).getStyle()).build();
        } catch (Exception e5) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e5);
            return null;
        }
    }

    @Override // p093w.j
    public final Typeface h(Context context, Resources resources, int i4, String str, int i5) {
        try {
            Font fontBuild = new Font.Builder(resources, i4).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception e5) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e5);
            return null;
        }
    }

    public final FontFamily n(l[] lVarArr, ContentResolver contentResolver) {
        Font fontBuild;
        FontFamily.Builder builder = null;
        for (l lVar : lVarArr) {
            if (Objects.equals(lVar.f98a.getScheme(), "systemfont")) {
                fontBuild = o(lVar);
            } else {
                try {
                    Uri uri = lVar.f98a;
                    String str = lVar.f101e;
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        }
                        fontBuild = null;
                    } else {
                        try {
                            Font.Builder ttcIndex = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(lVar.f100c).setSlant(lVar.d ? 1 : 0).setTtcIndex(lVar.f99b);
                            if (!TextUtils.isEmpty(str)) {
                                ttcIndex.setFontVariationSettings(str);
                            }
                            fontBuild = ttcIndex.build();
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                } catch (IOException e5) {
                    Log.w("TypefaceCompatApi29Impl", "Font load failed", e5);
                    fontBuild = null;
                }
            }
            if (fontBuild != null) {
                if (builder == null) {
                    builder = new FontFamily.Builder(fontBuild);
                } else {
                    builder.addFont(fontBuild);
                }
            }
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    public Font o(l lVar) {
        throw new UnsupportedOperationException("Getting font from Typeface is not supported before API31");
    }
}
