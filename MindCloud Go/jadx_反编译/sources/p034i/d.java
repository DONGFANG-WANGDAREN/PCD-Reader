package p034i;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p023f.a;
import p038j.i;
import p042k.N;

/* JADX INFO: loaded from: classes.dex */
public final class d extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Class[] f6019e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Class[] f6020f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f6021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f6022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f6023c;
    public Object d;

    static {
        Class[] clsArr = {Context.class};
        f6019e = clsArr;
        f6020f = clsArr;
    }

    public d(Context context) {
        super(context);
        this.f6023c = context;
        Object[] objArr = {context};
        this.f6021a = objArr;
        this.f6022b = objArr;
    }

    public static Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    public final void b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        int i4;
        ColorStateList colorStateList;
        int resourceId;
        c cVar = new c(this, menu);
        int eventType = xmlPullParser.getEventType();
        do {
            i4 = 2;
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlPullParser.next();
                break;
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        boolean z4 = false;
        boolean z5 = false;
        String str = null;
        while (!z4) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType == i4) {
                if (!z5) {
                    String name2 = xmlPullParser.getName();
                    if (name2.equals("group")) {
                        TypedArray typedArrayObtainStyledAttributes = this.f6023c.obtainStyledAttributes(attributeSet, a.f5236l);
                        cVar.f6000b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                        cVar.f6001c = typedArrayObtainStyledAttributes.getInt(3, 0);
                        cVar.d = typedArrayObtainStyledAttributes.getInt(4, 0);
                        cVar.f6002e = typedArrayObtainStyledAttributes.getInt(5, 0);
                        cVar.f6003f = typedArrayObtainStyledAttributes.getBoolean(i4, true);
                        cVar.g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                    } else if (name2.equals("item")) {
                        int[] iArr = a.f5237m;
                        Context context = this.f6023c;
                        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr);
                        cVar.f6005i = typedArrayObtainStyledAttributes2.getResourceId(i4, 0);
                        cVar.f6006j = (typedArrayObtainStyledAttributes2.getInt(6, cVar.d) & 65535) | (typedArrayObtainStyledAttributes2.getInt(5, cVar.f6001c) & (-65536));
                        cVar.f6007k = typedArrayObtainStyledAttributes2.getText(7);
                        cVar.f6008l = typedArrayObtainStyledAttributes2.getText(8);
                        cVar.f6009m = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
                        String string = typedArrayObtainStyledAttributes2.getString(9);
                        cVar.n = string == null ? (char) 0 : string.charAt(0);
                        cVar.f6010o = typedArrayObtainStyledAttributes2.getInt(16, 4096);
                        String string2 = typedArrayObtainStyledAttributes2.getString(10);
                        cVar.f6011p = string2 == null ? (char) 0 : string2.charAt(0);
                        cVar.f6012q = typedArrayObtainStyledAttributes2.getInt(20, 4096);
                        if (typedArrayObtainStyledAttributes2.hasValue(11)) {
                            cVar.f6013r = typedArrayObtainStyledAttributes2.getBoolean(11, false) ? 1 : 0;
                        } else {
                            cVar.f6013r = cVar.f6002e;
                        }
                        cVar.f6014s = typedArrayObtainStyledAttributes2.getBoolean(3, false);
                        cVar.f6015t = typedArrayObtainStyledAttributes2.getBoolean(4, cVar.f6003f);
                        cVar.u = typedArrayObtainStyledAttributes2.getBoolean(1, cVar.g);
                        cVar.f6016v = typedArrayObtainStyledAttributes2.getInt(21, -1);
                        cVar.y = typedArrayObtainStyledAttributes2.getString(12);
                        cVar.f6017w = typedArrayObtainStyledAttributes2.getResourceId(13, 0);
                        cVar.x = typedArrayObtainStyledAttributes2.getString(15);
                        String string3 = typedArrayObtainStyledAttributes2.getString(14);
                        boolean z6 = string3 != null;
                        if (z6 && cVar.f6017w == 0 && cVar.x == null) {
                            if (cVar.a(string3, f6020f, this.f6022b) != null) {
                                throw new ClassCastException();
                            }
                        } else if (z6) {
                            Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                        }
                        cVar.f6018z = typedArrayObtainStyledAttributes2.getText(17);
                        cVar.f5995A = typedArrayObtainStyledAttributes2.getText(22);
                        if (typedArrayObtainStyledAttributes2.hasValue(19)) {
                            cVar.f5997C = N.c(typedArrayObtainStyledAttributes2.getInt(19, -1), cVar.f5997C);
                        } else {
                            cVar.f5997C = null;
                        }
                        if (typedArrayObtainStyledAttributes2.hasValue(18)) {
                            if (!typedArrayObtainStyledAttributes2.hasValue(18) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(18, 0)) == 0 || (colorStateList = d4.a.r(context, resourceId)) == null) {
                                colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(18);
                            }
                            cVar.f5996B = colorStateList;
                        } else {
                            cVar.f5996B = null;
                        }
                        typedArrayObtainStyledAttributes2.recycle();
                        cVar.f6004h = false;
                        xmlPullParser = xmlPullParser;
                    } else if (name2.equals("menu")) {
                        cVar.f6004h = true;
                        SubMenu subMenuAddSubMenu = cVar.f5999a.addSubMenu(cVar.f6000b, cVar.f6005i, cVar.f6006j, cVar.f6007k);
                        cVar.b(subMenuAddSubMenu.getItem());
                        xmlPullParser = xmlPullParser;
                        b(xmlPullParser, attributeSet, subMenuAddSubMenu);
                    } else {
                        xmlPullParser = xmlPullParser;
                        str = name2;
                        z5 = true;
                    }
                }
                z4 = z4;
            } else if (eventType != 3) {
                z4 = z4;
            } else {
                String name3 = xmlPullParser.getName();
                if (z5 && name3.equals(str)) {
                    xmlPullParser = xmlPullParser;
                    z5 = false;
                    str = null;
                } else {
                    if (name3.equals("group")) {
                        cVar.f6000b = 0;
                        cVar.f6001c = 0;
                        cVar.d = 0;
                        cVar.f6002e = 0;
                        cVar.f6003f = true;
                        cVar.g = true;
                    } else if (name3.equals("item")) {
                        if (!cVar.f6004h) {
                            cVar.f6004h = true;
                            cVar.b(cVar.f5999a.add(cVar.f6000b, cVar.f6005i, cVar.f6006j, cVar.f6007k));
                        }
                    } else if (name3.equals("menu")) {
                        z4 = true;
                    }
                    z4 = z4;
                }
            }
            eventType = xmlPullParser.next();
            i4 = 2;
            z4 = z4;
            z5 = z5;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i4, Menu menu) {
        if (!(menu instanceof i)) {
            super.inflate(i4, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.f6023c.getResources().getLayout(i4);
                    b(layout, Xml.asAttributeSet(layout), menu);
                    layout.close();
                } catch (IOException e5) {
                    throw new InflateException("Error inflating menu XML", e5);
                }
            } catch (XmlPullParserException e6) {
                throw new InflateException("Error inflating menu XML", e6);
            }
        } catch (Throwable th) {
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
