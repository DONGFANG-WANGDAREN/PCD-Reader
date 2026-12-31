package p065p3;

import L1.g;
import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import h3.f;
import h3.k;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p000a.a;
import p017d2.j;
import p018d3.b;
import p053n0.K;

/* JADX INFO: renamed from: p3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0301a implements b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public SharedPreferences f7881k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final K f7882l = new K();

    public static void d(f fVar, final C0301a c0301a) {
        g gVarC = fVar.c(new k());
        C0302b c0302b = C0302b.f7883e;
        B2.b bVar = new B2.b(fVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.remove", c0302b, gVarC);
        if (c0301a != null) {
            final int i4 = 0;
            bVar.o(new h3.b(c0301a) { // from class: p3.c

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ C0301a f7885l;

                {
                    this.f7885l = c0301a;
                }

                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    switch (i4) {
                        case 0:
                            C0301a c0301a2 = this.f7885l;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c0301a2.f7881k.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = a.i0(th);
                            }
                            jVar.V(arrayList);
                            break;
                        case 1:
                            C0301a c0301a3 = this.f7885l;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c0301a3.f7881k.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = a.i0(th2);
                            }
                            jVar.V(arrayList2);
                            break;
                        case 2:
                            C0301a c0301a4 = this.f7885l;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c0301a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = a.i0(th3);
                            }
                            jVar.V(arrayList4);
                            break;
                        case 3:
                            C0301a c0301a5 = this.f7885l;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c0301a5.f7881k.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = a.i0(th4);
                            }
                            jVar.V(arrayList6);
                            break;
                        case 4:
                            C0301a c0301a6 = this.f7885l;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d = (Double) arrayList9.get(1);
                            try {
                                c0301a6.getClass();
                                String string = Double.toString(d.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c0301a6.f7881k.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = a.i0(th5);
                            }
                            jVar.V(arrayList8);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0301a c0301a7 = this.f7885l;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c0301a7.f7881k.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = a.i0(th6);
                            }
                            jVar.V(arrayList10);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0301a c0301a8 = this.f7885l;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c0301a8.f7881k.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c0301a8.f7882l.h(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = a.i0(th7);
                            }
                            jVar.V(arrayList12);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0301a c0301a9 = this.f7885l;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c0301a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = a.i0(th8);
                            }
                            jVar.V(arrayList14);
                            break;
                        default:
                            C0301a c0301a10 = this.f7885l;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c0301a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = a.i0(th9);
                            }
                            jVar.V(arrayList16);
                            break;
                    }
                }
            });
        } else {
            bVar.o(null);
        }
        B2.b bVar2 = new B2.b(fVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setBool", c0302b, gVarC);
        if (c0301a != null) {
            final int i5 = 1;
            bVar2.o(new h3.b(c0301a) { // from class: p3.c

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ C0301a f7885l;

                {
                    this.f7885l = c0301a;
                }

                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    switch (i5) {
                        case 0:
                            C0301a c0301a2 = this.f7885l;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c0301a2.f7881k.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = a.i0(th);
                            }
                            jVar.V(arrayList);
                            break;
                        case 1:
                            C0301a c0301a3 = this.f7885l;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c0301a3.f7881k.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = a.i0(th2);
                            }
                            jVar.V(arrayList2);
                            break;
                        case 2:
                            C0301a c0301a4 = this.f7885l;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c0301a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = a.i0(th3);
                            }
                            jVar.V(arrayList4);
                            break;
                        case 3:
                            C0301a c0301a5 = this.f7885l;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c0301a5.f7881k.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = a.i0(th4);
                            }
                            jVar.V(arrayList6);
                            break;
                        case 4:
                            C0301a c0301a6 = this.f7885l;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d = (Double) arrayList9.get(1);
                            try {
                                c0301a6.getClass();
                                String string = Double.toString(d.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c0301a6.f7881k.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = a.i0(th5);
                            }
                            jVar.V(arrayList8);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0301a c0301a7 = this.f7885l;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c0301a7.f7881k.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = a.i0(th6);
                            }
                            jVar.V(arrayList10);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0301a c0301a8 = this.f7885l;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c0301a8.f7881k.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c0301a8.f7882l.h(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = a.i0(th7);
                            }
                            jVar.V(arrayList12);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0301a c0301a9 = this.f7885l;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c0301a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = a.i0(th8);
                            }
                            jVar.V(arrayList14);
                            break;
                        default:
                            C0301a c0301a10 = this.f7885l;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c0301a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = a.i0(th9);
                            }
                            jVar.V(arrayList16);
                            break;
                    }
                }
            });
        } else {
            bVar2.o(null);
        }
        B2.b bVar3 = new B2.b(fVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setString", c0302b, gVarC);
        if (c0301a != null) {
            final int i6 = 2;
            bVar3.o(new h3.b(c0301a) { // from class: p3.c

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ C0301a f7885l;

                {
                    this.f7885l = c0301a;
                }

                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    switch (i6) {
                        case 0:
                            C0301a c0301a2 = this.f7885l;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c0301a2.f7881k.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = a.i0(th);
                            }
                            jVar.V(arrayList);
                            break;
                        case 1:
                            C0301a c0301a3 = this.f7885l;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c0301a3.f7881k.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = a.i0(th2);
                            }
                            jVar.V(arrayList2);
                            break;
                        case 2:
                            C0301a c0301a4 = this.f7885l;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c0301a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = a.i0(th3);
                            }
                            jVar.V(arrayList4);
                            break;
                        case 3:
                            C0301a c0301a5 = this.f7885l;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c0301a5.f7881k.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = a.i0(th4);
                            }
                            jVar.V(arrayList6);
                            break;
                        case 4:
                            C0301a c0301a6 = this.f7885l;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d = (Double) arrayList9.get(1);
                            try {
                                c0301a6.getClass();
                                String string = Double.toString(d.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c0301a6.f7881k.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = a.i0(th5);
                            }
                            jVar.V(arrayList8);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0301a c0301a7 = this.f7885l;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c0301a7.f7881k.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = a.i0(th6);
                            }
                            jVar.V(arrayList10);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0301a c0301a8 = this.f7885l;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c0301a8.f7881k.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c0301a8.f7882l.h(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = a.i0(th7);
                            }
                            jVar.V(arrayList12);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0301a c0301a9 = this.f7885l;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c0301a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = a.i0(th8);
                            }
                            jVar.V(arrayList14);
                            break;
                        default:
                            C0301a c0301a10 = this.f7885l;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c0301a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = a.i0(th9);
                            }
                            jVar.V(arrayList16);
                            break;
                    }
                }
            });
        } else {
            bVar3.o(null);
        }
        B2.b bVar4 = new B2.b(fVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setInt", c0302b, gVarC);
        if (c0301a != null) {
            final int i7 = 3;
            bVar4.o(new h3.b(c0301a) { // from class: p3.c

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ C0301a f7885l;

                {
                    this.f7885l = c0301a;
                }

                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    switch (i7) {
                        case 0:
                            C0301a c0301a2 = this.f7885l;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c0301a2.f7881k.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = a.i0(th);
                            }
                            jVar.V(arrayList);
                            break;
                        case 1:
                            C0301a c0301a3 = this.f7885l;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c0301a3.f7881k.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = a.i0(th2);
                            }
                            jVar.V(arrayList2);
                            break;
                        case 2:
                            C0301a c0301a4 = this.f7885l;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c0301a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = a.i0(th3);
                            }
                            jVar.V(arrayList4);
                            break;
                        case 3:
                            C0301a c0301a5 = this.f7885l;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c0301a5.f7881k.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = a.i0(th4);
                            }
                            jVar.V(arrayList6);
                            break;
                        case 4:
                            C0301a c0301a6 = this.f7885l;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d = (Double) arrayList9.get(1);
                            try {
                                c0301a6.getClass();
                                String string = Double.toString(d.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c0301a6.f7881k.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = a.i0(th5);
                            }
                            jVar.V(arrayList8);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0301a c0301a7 = this.f7885l;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c0301a7.f7881k.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = a.i0(th6);
                            }
                            jVar.V(arrayList10);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0301a c0301a8 = this.f7885l;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c0301a8.f7881k.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c0301a8.f7882l.h(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = a.i0(th7);
                            }
                            jVar.V(arrayList12);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0301a c0301a9 = this.f7885l;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c0301a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = a.i0(th8);
                            }
                            jVar.V(arrayList14);
                            break;
                        default:
                            C0301a c0301a10 = this.f7885l;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c0301a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = a.i0(th9);
                            }
                            jVar.V(arrayList16);
                            break;
                    }
                }
            });
        } else {
            bVar4.o(null);
        }
        B2.b bVar5 = new B2.b(fVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setDouble", c0302b, gVarC);
        if (c0301a != null) {
            final int i8 = 4;
            bVar5.o(new h3.b(c0301a) { // from class: p3.c

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ C0301a f7885l;

                {
                    this.f7885l = c0301a;
                }

                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    switch (i8) {
                        case 0:
                            C0301a c0301a2 = this.f7885l;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c0301a2.f7881k.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = a.i0(th);
                            }
                            jVar.V(arrayList);
                            break;
                        case 1:
                            C0301a c0301a3 = this.f7885l;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c0301a3.f7881k.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = a.i0(th2);
                            }
                            jVar.V(arrayList2);
                            break;
                        case 2:
                            C0301a c0301a4 = this.f7885l;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c0301a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = a.i0(th3);
                            }
                            jVar.V(arrayList4);
                            break;
                        case 3:
                            C0301a c0301a5 = this.f7885l;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c0301a5.f7881k.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = a.i0(th4);
                            }
                            jVar.V(arrayList6);
                            break;
                        case 4:
                            C0301a c0301a6 = this.f7885l;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d = (Double) arrayList9.get(1);
                            try {
                                c0301a6.getClass();
                                String string = Double.toString(d.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c0301a6.f7881k.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = a.i0(th5);
                            }
                            jVar.V(arrayList8);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0301a c0301a7 = this.f7885l;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c0301a7.f7881k.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = a.i0(th6);
                            }
                            jVar.V(arrayList10);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0301a c0301a8 = this.f7885l;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c0301a8.f7881k.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c0301a8.f7882l.h(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = a.i0(th7);
                            }
                            jVar.V(arrayList12);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0301a c0301a9 = this.f7885l;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c0301a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = a.i0(th8);
                            }
                            jVar.V(arrayList14);
                            break;
                        default:
                            C0301a c0301a10 = this.f7885l;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c0301a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = a.i0(th9);
                            }
                            jVar.V(arrayList16);
                            break;
                    }
                }
            });
        } else {
            bVar5.o(null);
        }
        B2.b bVar6 = new B2.b(fVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setEncodedStringList", c0302b, gVarC);
        if (c0301a != null) {
            final int i9 = 5;
            bVar6.o(new h3.b(c0301a) { // from class: p3.c

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ C0301a f7885l;

                {
                    this.f7885l = c0301a;
                }

                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    switch (i9) {
                        case 0:
                            C0301a c0301a2 = this.f7885l;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c0301a2.f7881k.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = a.i0(th);
                            }
                            jVar.V(arrayList);
                            break;
                        case 1:
                            C0301a c0301a3 = this.f7885l;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c0301a3.f7881k.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = a.i0(th2);
                            }
                            jVar.V(arrayList2);
                            break;
                        case 2:
                            C0301a c0301a4 = this.f7885l;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c0301a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = a.i0(th3);
                            }
                            jVar.V(arrayList4);
                            break;
                        case 3:
                            C0301a c0301a5 = this.f7885l;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c0301a5.f7881k.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = a.i0(th4);
                            }
                            jVar.V(arrayList6);
                            break;
                        case 4:
                            C0301a c0301a6 = this.f7885l;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d = (Double) arrayList9.get(1);
                            try {
                                c0301a6.getClass();
                                String string = Double.toString(d.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c0301a6.f7881k.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = a.i0(th5);
                            }
                            jVar.V(arrayList8);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0301a c0301a7 = this.f7885l;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c0301a7.f7881k.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = a.i0(th6);
                            }
                            jVar.V(arrayList10);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0301a c0301a8 = this.f7885l;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c0301a8.f7881k.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c0301a8.f7882l.h(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = a.i0(th7);
                            }
                            jVar.V(arrayList12);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0301a c0301a9 = this.f7885l;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c0301a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = a.i0(th8);
                            }
                            jVar.V(arrayList14);
                            break;
                        default:
                            C0301a c0301a10 = this.f7885l;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c0301a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = a.i0(th9);
                            }
                            jVar.V(arrayList16);
                            break;
                    }
                }
            });
        } else {
            bVar6.o(null);
        }
        B2.b bVar7 = new B2.b(fVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setDeprecatedStringList", c0302b, gVarC);
        if (c0301a != null) {
            final int i10 = 6;
            bVar7.o(new h3.b(c0301a) { // from class: p3.c

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ C0301a f7885l;

                {
                    this.f7885l = c0301a;
                }

                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    switch (i10) {
                        case 0:
                            C0301a c0301a2 = this.f7885l;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c0301a2.f7881k.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = a.i0(th);
                            }
                            jVar.V(arrayList);
                            break;
                        case 1:
                            C0301a c0301a3 = this.f7885l;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c0301a3.f7881k.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = a.i0(th2);
                            }
                            jVar.V(arrayList2);
                            break;
                        case 2:
                            C0301a c0301a4 = this.f7885l;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c0301a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = a.i0(th3);
                            }
                            jVar.V(arrayList4);
                            break;
                        case 3:
                            C0301a c0301a5 = this.f7885l;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c0301a5.f7881k.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = a.i0(th4);
                            }
                            jVar.V(arrayList6);
                            break;
                        case 4:
                            C0301a c0301a6 = this.f7885l;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d = (Double) arrayList9.get(1);
                            try {
                                c0301a6.getClass();
                                String string = Double.toString(d.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c0301a6.f7881k.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = a.i0(th5);
                            }
                            jVar.V(arrayList8);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0301a c0301a7 = this.f7885l;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c0301a7.f7881k.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = a.i0(th6);
                            }
                            jVar.V(arrayList10);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0301a c0301a8 = this.f7885l;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c0301a8.f7881k.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c0301a8.f7882l.h(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = a.i0(th7);
                            }
                            jVar.V(arrayList12);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0301a c0301a9 = this.f7885l;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c0301a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = a.i0(th8);
                            }
                            jVar.V(arrayList14);
                            break;
                        default:
                            C0301a c0301a10 = this.f7885l;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c0301a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = a.i0(th9);
                            }
                            jVar.V(arrayList16);
                            break;
                    }
                }
            });
        } else {
            bVar7.o(null);
        }
        B2.b bVar8 = new B2.b(fVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.clear", c0302b, gVarC);
        if (c0301a != null) {
            final int i11 = 7;
            bVar8.o(new h3.b(c0301a) { // from class: p3.c

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ C0301a f7885l;

                {
                    this.f7885l = c0301a;
                }

                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    switch (i11) {
                        case 0:
                            C0301a c0301a2 = this.f7885l;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c0301a2.f7881k.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = a.i0(th);
                            }
                            jVar.V(arrayList);
                            break;
                        case 1:
                            C0301a c0301a3 = this.f7885l;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c0301a3.f7881k.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = a.i0(th2);
                            }
                            jVar.V(arrayList2);
                            break;
                        case 2:
                            C0301a c0301a4 = this.f7885l;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c0301a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = a.i0(th3);
                            }
                            jVar.V(arrayList4);
                            break;
                        case 3:
                            C0301a c0301a5 = this.f7885l;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c0301a5.f7881k.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = a.i0(th4);
                            }
                            jVar.V(arrayList6);
                            break;
                        case 4:
                            C0301a c0301a6 = this.f7885l;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d = (Double) arrayList9.get(1);
                            try {
                                c0301a6.getClass();
                                String string = Double.toString(d.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c0301a6.f7881k.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = a.i0(th5);
                            }
                            jVar.V(arrayList8);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0301a c0301a7 = this.f7885l;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c0301a7.f7881k.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = a.i0(th6);
                            }
                            jVar.V(arrayList10);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0301a c0301a8 = this.f7885l;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c0301a8.f7881k.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c0301a8.f7882l.h(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = a.i0(th7);
                            }
                            jVar.V(arrayList12);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0301a c0301a9 = this.f7885l;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c0301a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = a.i0(th8);
                            }
                            jVar.V(arrayList14);
                            break;
                        default:
                            C0301a c0301a10 = this.f7885l;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c0301a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = a.i0(th9);
                            }
                            jVar.V(arrayList16);
                            break;
                    }
                }
            });
        } else {
            bVar8.o(null);
        }
        B2.b bVar9 = new B2.b(fVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.getAll", c0302b, gVarC);
        if (c0301a == null) {
            bVar9.o(null);
        } else {
            final int i12 = 8;
            bVar9.o(new h3.b(c0301a) { // from class: p3.c

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ C0301a f7885l;

                {
                    this.f7885l = c0301a;
                }

                @Override // h3.b
                public final void c(Object obj, j jVar) {
                    switch (i12) {
                        case 0:
                            C0301a c0301a2 = this.f7885l;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c0301a2.f7881k.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = a.i0(th);
                            }
                            jVar.V(arrayList);
                            break;
                        case 1:
                            C0301a c0301a3 = this.f7885l;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c0301a3.f7881k.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = a.i0(th2);
                            }
                            jVar.V(arrayList2);
                            break;
                        case 2:
                            C0301a c0301a4 = this.f7885l;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c0301a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = a.i0(th3);
                            }
                            jVar.V(arrayList4);
                            break;
                        case 3:
                            C0301a c0301a5 = this.f7885l;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c0301a5.f7881k.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = a.i0(th4);
                            }
                            jVar.V(arrayList6);
                            break;
                        case 4:
                            C0301a c0301a6 = this.f7885l;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d = (Double) arrayList9.get(1);
                            try {
                                c0301a6.getClass();
                                String string = Double.toString(d.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c0301a6.f7881k.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + string).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = a.i0(th5);
                            }
                            jVar.V(arrayList8);
                            break;
                        case M.j.STRING_FIELD_NUMBER /* 5 */:
                            C0301a c0301a7 = this.f7885l;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c0301a7.f7881k.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = a.i0(th6);
                            }
                            jVar.V(arrayList10);
                            break;
                        case M.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C0301a c0301a8 = this.f7885l;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c0301a8.f7881k.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c0301a8.f7882l.h(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = a.i0(th7);
                            }
                            jVar.V(arrayList12);
                            break;
                        case M.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C0301a c0301a9 = this.f7885l;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c0301a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = a.i0(th8);
                            }
                            jVar.V(arrayList14);
                            break;
                        default:
                            C0301a c0301a10 = this.f7885l;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c0301a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = a.i0(th9);
                            }
                            jVar.V(arrayList16);
                            break;
                    }
                }
            });
        }
    }

    public final Boolean a(String str, List list) {
        SharedPreferences.Editor editorEdit = this.f7881k.edit();
        Map<String, ?> all = this.f7881k.getAll();
        ArrayList arrayList = new ArrayList();
        for (String str2 : all.keySet()) {
            if (str2.startsWith(str) && (list == null || list.contains(str2))) {
                arrayList.add(str2);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            editorEdit.remove((String) it.next());
        }
        return Boolean.valueOf(editorEdit.commit());
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final HashMap b(String str, List list) {
        Object bigInteger;
        Object objValueOf;
        Set hashSet = list == null ? null : new HashSet(list);
        Map<String, ?> all = this.f7881k.getAll();
        HashMap map = new HashMap();
        for (String str2 : all.keySet()) {
            if (str2.startsWith(str) && (hashSet == null || hashSet.contains(str2))) {
                Object obj = all.get(str2);
                Objects.requireNonNull(obj);
                boolean z4 = obj instanceof String;
                K k4 = this.f7882l;
                if (z4) {
                    String str3 = (String) obj;
                    if (str3.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu")) {
                        objValueOf = obj;
                        if (!str3.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!")) {
                            String strSubstring = str3.substring(40);
                            k4.getClass();
                            try {
                                objValueOf = (List) new L(new ByteArrayInputStream(Base64.decode(strSubstring, 0))).readObject();
                            } catch (IOException | ClassNotFoundException e5) {
                                throw new RuntimeException(e5);
                            }
                        }
                    } else if (str3.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBCaWdJbnRlZ2Vy")) {
                        bigInteger = new BigInteger(str3.substring(44), 36);
                        objValueOf = bigInteger;
                    } else {
                        objValueOf = obj;
                        if (str3.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu")) {
                            objValueOf = Double.valueOf(str3.substring(40));
                        }
                    }
                } else {
                    boolean z5 = obj instanceof Set;
                    objValueOf = obj;
                    if (z5) {
                        ArrayList arrayList = new ArrayList((Set) obj);
                        this.f7881k.edit().remove(str2).putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + k4.h(arrayList)).apply();
                        bigInteger = arrayList;
                        objValueOf = bigInteger;
                    }
                }
                map.put(str2, objValueOf);
            }
        }
        return map;
    }

    public final Boolean c(String str, String str2) {
        if (str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu") || str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBCaWdJbnRlZ2Vy") || str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu")) {
            throw new RuntimeException("StorageError: This string cannot be stored as it clashes with special identifier prefixes");
        }
        return Boolean.valueOf(this.f7881k.edit().putString(str, str2).commit());
    }

    @Override // p018d3.b
    public final void onAttachedToEngine(p018d3.a aVar) {
        f fVar = aVar.f5011b;
        this.f7881k = aVar.f5010a.getSharedPreferences("FlutterSharedPreferences", 0);
        try {
            d(fVar, this);
        } catch (Exception e5) {
            Log.e("SharedPreferencesPlugin", "Received exception while setting up SharedPreferencesPlugin", e5);
        }
    }

    @Override // p018d3.b
    public final void onDetachedFromEngine(p018d3.a aVar) {
        d(aVar.f5011b, null);
    }
}
