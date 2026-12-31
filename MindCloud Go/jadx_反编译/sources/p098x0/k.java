package p098x0;

import B0.c;
import M.j;
import T0.b;
import T2.d;
import U.C0082g;
import U.C0090o;
import U.C0091p;
import U.Q;
import U.T;
import U.d0;
import U.e0;
import X.AbstractC0126a;
import X.AbstractC0129d;
import X.G;
import X.RunnableC0133h;
import X.t;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import android.util.Range;
import android.util.SparseArray;
import android.view.Surface;
import io.sentry.SentryLockReason;
import io.sentry.logger.LoggerBatchProcessor;
import io.sentry.vendor.Base64;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;
import p000a.a;
import p001a0.f;
import p006b0.AbstractC0166a;
import p006b0.C0167b;
import p006b0.C0168c;
import p006b0.C0169d;
import p006b0.C0175j;
import p006b0.l0;
import p006b0.n0;
import p011c0.e;
import p015d0.o;
import p043k0.i;
import p043k0.m;
import p043k0.n;
import p043k0.r;
import p043k0.s;
import p043k0.w;
import p072r0.B;
import p072r0.c0;
import p091v2.I;
import p091v2.a0;

/* JADX INFO: loaded from: classes.dex */
public final class k extends r {

    /* JADX INFO: renamed from: J1, reason: collision with root package name */
    public static final int[] f9126J1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};

    /* JADX INFO: renamed from: K1, reason: collision with root package name */
    public static boolean f9127K1;

    /* JADX INFO: renamed from: L1, reason: collision with root package name */
    public static boolean f9128L1;

    /* JADX INFO: renamed from: A1, reason: collision with root package name */
    public int f9129A1;

    /* JADX INFO: renamed from: B1, reason: collision with root package name */
    public boolean f9130B1;

    /* JADX INFO: renamed from: C1, reason: collision with root package name */
    public int f9131C1;

    /* JADX INFO: renamed from: D1, reason: collision with root package name */
    public j f9132D1;
    public s E1;

    /* JADX INFO: renamed from: F1, reason: collision with root package name */
    public long f9133F1;

    /* JADX INFO: renamed from: G1, reason: collision with root package name */
    public long f9134G1;
    public boolean H1;

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public int f9135I1;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public final Context f9136R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public final boolean f9137S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public final o f9138T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public final int f9139U0;
    public final boolean V0;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public final t f9140W0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public final b f9141X0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public final long f9142Y0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public final u f9143Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public final PriorityQueue f9144a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public c f9145b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public boolean f9146c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public boolean f9147d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public E f9148e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public boolean f9149f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public int f9150g1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public List f9151h1;
    public Surface i1;
    public m j1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public t f9152k1;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public boolean f9153l1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public int f9154m1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public int f9155n1;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public long f9156o1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public int f9157p1;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public int f9158q1;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public int f9159r1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public n0 f9160s1;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    public long f9161t1;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    public boolean f9162u1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public long f9163v1;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    public int f9164w1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public long f9165x1;
    public e0 y1;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    public e0 f9166z1;

    /* JADX WARN: Illegal instructions before constructor call */
    public k(i iVar) {
        Context context = iVar.f9119a;
        super(context.getApplicationContext(), 2, iVar.f9121c, 30.0f);
        Context applicationContext = context.getApplicationContext();
        this.f9136R0 = applicationContext;
        this.f9139U0 = iVar.g;
        this.f9148e1 = null;
        this.f9138T0 = new o(iVar.f9122e, iVar.f9123f, 1);
        this.f9137S0 = this.f9148e1 == null;
        this.f9140W0 = new t(applicationContext, this, iVar.d);
        this.f9141X0 = new b();
        this.V0 = "NVIDIA".equals(Build.MANUFACTURER);
        this.f9152k1 = t.f2801c;
        this.f9154m1 = 1;
        this.f9155n1 = 0;
        this.y1 = e0.d;
        this.f9131C1 = 0;
        this.f9166z1 = null;
        this.f9129A1 = -1000;
        this.f9133F1 = -9223372036854775807L;
        this.f9134G1 = -9223372036854775807L;
        this.f9144a1 = new PriorityQueue();
        this.f9142Y0 = -9223372036854775807L;
        this.f9143Z0 = null;
        this.f9160s1 = null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0124  */
    /* JADX WARN: Code duplicated, block: B:102:0x0127  */
    /* JADX WARN: Code duplicated, block: B:105:0x0130  */
    /* JADX WARN: Code duplicated, block: B:106:0x0134  */
    /* JADX WARN: Code duplicated, block: B:109:0x013d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0141  */
    /* JADX WARN: Code duplicated, block: B:113:0x014a  */
    /* JADX WARN: Code duplicated, block: B:114:0x014e  */
    /* JADX WARN: Code duplicated, block: B:117:0x0157  */
    /* JADX WARN: Code duplicated, block: B:118:0x015b  */
    /* JADX WARN: Code duplicated, block: B:121:0x0164  */
    /* JADX WARN: Code duplicated, block: B:122:0x0168  */
    /* JADX WARN: Code duplicated, block: B:125:0x0171  */
    /* JADX WARN: Code duplicated, block: B:126:0x0175  */
    /* JADX WARN: Code duplicated, block: B:129:0x017e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0182  */
    /* JADX WARN: Code duplicated, block: B:133:0x018b  */
    /* JADX WARN: Code duplicated, block: B:134:0x018f  */
    /* JADX WARN: Code duplicated, block: B:137:0x0198  */
    /* JADX WARN: Code duplicated, block: B:138:0x019c  */
    /* JADX WARN: Code duplicated, block: B:141:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:142:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:145:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:146:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:149:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:150:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:153:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:154:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:157:0x01de  */
    /* JADX WARN: Code duplicated, block: B:158:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:161:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:162:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:165:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:166:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:169:0x0208  */
    /* JADX WARN: Code duplicated, block: B:170:0x020c  */
    /* JADX WARN: Code duplicated, block: B:173:0x0216  */
    /* JADX WARN: Code duplicated, block: B:174:0x021a  */
    /* JADX WARN: Code duplicated, block: B:177:0x0224  */
    /* JADX WARN: Code duplicated, block: B:178:0x0228  */
    /* JADX WARN: Code duplicated, block: B:181:0x0232  */
    /* JADX WARN: Code duplicated, block: B:182:0x0236  */
    /* JADX WARN: Code duplicated, block: B:185:0x0240  */
    /* JADX WARN: Code duplicated, block: B:186:0x0244  */
    /* JADX WARN: Code duplicated, block: B:189:0x024e  */
    /* JADX WARN: Code duplicated, block: B:190:0x0252  */
    /* JADX WARN: Code duplicated, block: B:193:0x025c  */
    /* JADX WARN: Code duplicated, block: B:194:0x0260  */
    /* JADX WARN: Code duplicated, block: B:197:0x026a  */
    /* JADX WARN: Code duplicated, block: B:198:0x026e  */
    /* JADX WARN: Code duplicated, block: B:201:0x0278  */
    /* JADX WARN: Code duplicated, block: B:202:0x027c  */
    /* JADX WARN: Code duplicated, block: B:205:0x0286  */
    /* JADX WARN: Code duplicated, block: B:206:0x028a  */
    /* JADX WARN: Code duplicated, block: B:209:0x0294  */
    /* JADX WARN: Code duplicated, block: B:210:0x0298  */
    /* JADX WARN: Code duplicated, block: B:213:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:214:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:217:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:218:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:221:0x02be  */
    /* JADX WARN: Code duplicated, block: B:222:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:225:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:226:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:229:0x02da  */
    /* JADX WARN: Code duplicated, block: B:230:0x02de  */
    /* JADX WARN: Code duplicated, block: B:233:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:234:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:237:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:238:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:241:0x0304  */
    /* JADX WARN: Code duplicated, block: B:242:0x0308  */
    /* JADX WARN: Code duplicated, block: B:245:0x0312  */
    /* JADX WARN: Code duplicated, block: B:246:0x0316  */
    /* JADX WARN: Code duplicated, block: B:249:0x0320  */
    /* JADX WARN: Code duplicated, block: B:250:0x0324  */
    /* JADX WARN: Code duplicated, block: B:253:0x032e  */
    /* JADX WARN: Code duplicated, block: B:254:0x0332  */
    /* JADX WARN: Code duplicated, block: B:257:0x033c  */
    /* JADX WARN: Code duplicated, block: B:258:0x0340  */
    /* JADX WARN: Code duplicated, block: B:261:0x034a  */
    /* JADX WARN: Code duplicated, block: B:262:0x034e  */
    /* JADX WARN: Code duplicated, block: B:265:0x0358  */
    /* JADX WARN: Code duplicated, block: B:266:0x035c  */
    /* JADX WARN: Code duplicated, block: B:269:0x0366  */
    /* JADX WARN: Code duplicated, block: B:270:0x036a  */
    /* JADX WARN: Code duplicated, block: B:273:0x0374  */
    /* JADX WARN: Code duplicated, block: B:274:0x0378  */
    /* JADX WARN: Code duplicated, block: B:277:0x0382  */
    /* JADX WARN: Code duplicated, block: B:278:0x0386  */
    /* JADX WARN: Code duplicated, block: B:281:0x0390  */
    /* JADX WARN: Code duplicated, block: B:282:0x0394  */
    /* JADX WARN: Code duplicated, block: B:285:0x039e  */
    /* JADX WARN: Code duplicated, block: B:286:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:289:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:290:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:293:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:294:0x03be  */
    /* JADX WARN: Code duplicated, block: B:297:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:298:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:301:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:302:0x03da  */
    /* JADX WARN: Code duplicated, block: B:305:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:306:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:309:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:310:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:313:0x0400  */
    /* JADX WARN: Code duplicated, block: B:314:0x0404  */
    /* JADX WARN: Code duplicated, block: B:317:0x040e  */
    /* JADX WARN: Code duplicated, block: B:318:0x0412  */
    /* JADX WARN: Code duplicated, block: B:321:0x041c  */
    /* JADX WARN: Code duplicated, block: B:322:0x0420  */
    /* JADX WARN: Code duplicated, block: B:325:0x042a  */
    /* JADX WARN: Code duplicated, block: B:326:0x042e  */
    /* JADX WARN: Code duplicated, block: B:329:0x0438  */
    /* JADX WARN: Code duplicated, block: B:330:0x043c  */
    /* JADX WARN: Code duplicated, block: B:333:0x0446  */
    /* JADX WARN: Code duplicated, block: B:334:0x044a  */
    /* JADX WARN: Code duplicated, block: B:337:0x0454  */
    /* JADX WARN: Code duplicated, block: B:338:0x0458  */
    /* JADX WARN: Code duplicated, block: B:341:0x0462  */
    /* JADX WARN: Code duplicated, block: B:342:0x0466  */
    /* JADX WARN: Code duplicated, block: B:345:0x0470  */
    /* JADX WARN: Code duplicated, block: B:346:0x0474  */
    /* JADX WARN: Code duplicated, block: B:349:0x047e  */
    /* JADX WARN: Code duplicated, block: B:350:0x0482  */
    /* JADX WARN: Code duplicated, block: B:353:0x048c  */
    /* JADX WARN: Code duplicated, block: B:354:0x0490  */
    /* JADX WARN: Code duplicated, block: B:357:0x049a  */
    /* JADX WARN: Code duplicated, block: B:358:0x049e  */
    /* JADX WARN: Code duplicated, block: B:361:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:362:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:365:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:366:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:369:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:370:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:373:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:374:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:377:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:378:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:381:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:382:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:385:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:386:0x0500  */
    /* JADX WARN: Code duplicated, block: B:389:0x050a  */
    /* JADX WARN: Code duplicated, block: B:390:0x050e  */
    /* JADX WARN: Code duplicated, block: B:393:0x0518  */
    /* JADX WARN: Code duplicated, block: B:394:0x051c  */
    /* JADX WARN: Code duplicated, block: B:397:0x0526  */
    /* JADX WARN: Code duplicated, block: B:398:0x052a  */
    /* JADX WARN: Code duplicated, block: B:401:0x0534  */
    /* JADX WARN: Code duplicated, block: B:402:0x0538  */
    /* JADX WARN: Code duplicated, block: B:405:0x0542  */
    /* JADX WARN: Code duplicated, block: B:406:0x0546  */
    /* JADX WARN: Code duplicated, block: B:409:0x0550  */
    /* JADX WARN: Code duplicated, block: B:410:0x0554  */
    /* JADX WARN: Code duplicated, block: B:413:0x055e  */
    /* JADX WARN: Code duplicated, block: B:414:0x0562  */
    /* JADX WARN: Code duplicated, block: B:417:0x056c  */
    /* JADX WARN: Code duplicated, block: B:418:0x0570  */
    /* JADX WARN: Code duplicated, block: B:421:0x057a  */
    /* JADX WARN: Code duplicated, block: B:422:0x057e  */
    /* JADX WARN: Code duplicated, block: B:425:0x0588  */
    /* JADX WARN: Code duplicated, block: B:426:0x058c  */
    /* JADX WARN: Code duplicated, block: B:429:0x0596  */
    /* JADX WARN: Code duplicated, block: B:430:0x059a  */
    /* JADX WARN: Code duplicated, block: B:433:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:434:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:437:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:438:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:441:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:442:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:445:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:446:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:449:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:450:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:453:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:454:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:457:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:458:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:461:0x0606  */
    /* JADX WARN: Code duplicated, block: B:462:0x060a  */
    /* JADX WARN: Code duplicated, block: B:465:0x0614  */
    /* JADX WARN: Code duplicated, block: B:466:0x0618  */
    /* JADX WARN: Code duplicated, block: B:469:0x0622  */
    /* JADX WARN: Code duplicated, block: B:470:0x0626  */
    /* JADX WARN: Code duplicated, block: B:473:0x0630  */
    /* JADX WARN: Code duplicated, block: B:474:0x0634  */
    /* JADX WARN: Code duplicated, block: B:477:0x063e  */
    /* JADX WARN: Code duplicated, block: B:478:0x0642  */
    /* JADX WARN: Code duplicated, block: B:481:0x064c  */
    /* JADX WARN: Code duplicated, block: B:482:0x0650  */
    /* JADX WARN: Code duplicated, block: B:485:0x065a  */
    /* JADX WARN: Code duplicated, block: B:486:0x065e  */
    /* JADX WARN: Code duplicated, block: B:489:0x0668  */
    /* JADX WARN: Code duplicated, block: B:490:0x066c  */
    /* JADX WARN: Code duplicated, block: B:493:0x0676  */
    /* JADX WARN: Code duplicated, block: B:494:0x067a  */
    /* JADX WARN: Code duplicated, block: B:497:0x0684  */
    /* JADX WARN: Code duplicated, block: B:498:0x0688  */
    /* JADX WARN: Code duplicated, block: B:49:0x008b A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:501:0x0692  */
    /* JADX WARN: Code duplicated, block: B:502:0x0696  */
    /* JADX WARN: Code duplicated, block: B:505:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:506:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:509:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:510:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:513:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:514:0x06c0  */
    /* JADX WARN: Code duplicated, block: B:517:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:518:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:521:0x06d8  */
    /* JADX WARN: Code duplicated, block: B:522:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:525:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:526:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:529:0x06f4  */
    /* JADX WARN: Code duplicated, block: B:530:0x06f8  */
    /* JADX WARN: Code duplicated, block: B:533:0x0702  */
    /* JADX WARN: Code duplicated, block: B:534:0x0706  */
    /* JADX WARN: Code duplicated, block: B:537:0x0710  */
    /* JADX WARN: Code duplicated, block: B:538:0x0714  */
    /* JADX WARN: Code duplicated, block: B:541:0x071e  */
    /* JADX WARN: Code duplicated, block: B:542:0x0722  */
    /* JADX WARN: Code duplicated, block: B:545:0x072c  */
    /* JADX WARN: Code duplicated, block: B:546:0x0730  */
    /* JADX WARN: Code duplicated, block: B:549:0x073a  */
    /* JADX WARN: Code duplicated, block: B:552:0x0744  */
    /* JADX WARN: Code duplicated, block: B:553:0x0747  */
    /* JADX WARN: Code duplicated, block: B:556:0x0751  */
    /* JADX WARN: Code duplicated, block: B:557:0x0754  */
    /* JADX WARN: Code duplicated, block: B:55:0x009d A[Catch: all -> 0x08be, TRY_LEAVE, TryCatch #0 {all -> 0x08be, blocks: (B:7:0x000f, B:9:0x0013, B:11:0x0021, B:664:0x08b9, B:52:0x0092, B:55:0x009d, B:98:0x0118, B:667:0x08c0), top: B:672:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:560:0x075e  */
    /* JADX WARN: Code duplicated, block: B:561:0x0762  */
    /* JADX WARN: Code duplicated, block: B:564:0x076c  */
    /* JADX WARN: Code duplicated, block: B:565:0x0770  */
    /* JADX WARN: Code duplicated, block: B:568:0x077a  */
    /* JADX WARN: Code duplicated, block: B:569:0x077e  */
    /* JADX WARN: Code duplicated, block: B:572:0x0788  */
    /* JADX WARN: Code duplicated, block: B:573:0x078c  */
    /* JADX WARN: Code duplicated, block: B:576:0x0796  */
    /* JADX WARN: Code duplicated, block: B:577:0x079a  */
    /* JADX WARN: Code duplicated, block: B:580:0x07a4  */
    /* JADX WARN: Code duplicated, block: B:581:0x07a8  */
    /* JADX WARN: Code duplicated, block: B:584:0x07b2  */
    /* JADX WARN: Code duplicated, block: B:585:0x07b6  */
    /* JADX WARN: Code duplicated, block: B:588:0x07c0  */
    /* JADX WARN: Code duplicated, block: B:589:0x07c4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:592:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:593:0x07d2  */
    /* JADX WARN: Code duplicated, block: B:596:0x07dc  */
    /* JADX WARN: Code duplicated, block: B:597:0x07e0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:600:0x07ea  */
    /* JADX WARN: Code duplicated, block: B:601:0x07ee  */
    /* JADX WARN: Code duplicated, block: B:604:0x07f8  */
    /* JADX WARN: Code duplicated, block: B:605:0x07fc  */
    /* JADX WARN: Code duplicated, block: B:608:0x0806  */
    /* JADX WARN: Code duplicated, block: B:609:0x080a  */
    /* JADX WARN: Code duplicated, block: B:612:0x0814  */
    /* JADX WARN: Code duplicated, block: B:613:0x0818  */
    /* JADX WARN: Code duplicated, block: B:616:0x0822  */
    /* JADX WARN: Code duplicated, block: B:617:0x0826  */
    /* JADX WARN: Code duplicated, block: B:620:0x0830  */
    /* JADX WARN: Code duplicated, block: B:621:0x0834  */
    /* JADX WARN: Code duplicated, block: B:624:0x083e  */
    /* JADX WARN: Code duplicated, block: B:625:0x0842  */
    /* JADX WARN: Code duplicated, block: B:628:0x084c  */
    /* JADX WARN: Code duplicated, block: B:629:0x084f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:632:0x0859  */
    /* JADX WARN: Code duplicated, block: B:633:0x085b  */
    /* JADX WARN: Code duplicated, block: B:636:0x0865  */
    /* JADX WARN: Code duplicated, block: B:637:0x0867  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:640:0x0871  */
    /* JADX WARN: Code duplicated, block: B:641:0x0873  */
    /* JADX WARN: Code duplicated, block: B:644:0x087d  */
    /* JADX WARN: Code duplicated, block: B:645:0x087f  */
    /* JADX WARN: Code duplicated, block: B:648:0x0889  */
    /* JADX WARN: Code duplicated, block: B:649:0x088b  */
    /* JADX WARN: Code duplicated, block: B:652:0x0895  */
    /* JADX WARN: Code duplicated, block: B:653:0x0897  */
    /* JADX WARN: Code duplicated, block: B:656:0x08a1  */
    /* JADX WARN: Code duplicated, block: B:657:0x08a3  */
    /* JADX WARN: Code duplicated, block: B:660:0x08ad  */
    /* JADX WARN: Code duplicated, block: B:662:0x08b1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:682:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:683:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:684:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:685:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:686:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:687:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:688:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:689:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:690:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:691:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:692:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:693:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:694:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:695:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:696:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:697:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:698:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:699:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:700:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:701:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:702:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:703:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:704:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:705:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:706:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:707:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:708:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:709:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:710:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:711:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:712:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:713:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:714:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:715:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:716:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:717:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:718:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:719:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:720:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:721:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:722:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:723:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:724:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:725:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:726:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:727:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:728:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:729:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:730:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:731:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:732:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:733:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:734:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:735:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:736:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:737:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:738:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:739:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:740:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:741:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:742:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:743:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:744:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:745:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:746:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:747:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:748:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:749:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:750:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:751:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:752:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:753:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:754:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:755:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:756:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:757:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:758:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:759:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00db  */
    /* JADX WARN: Code duplicated, block: B:760:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:761:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:762:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:763:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:764:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:765:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:766:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:767:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:768:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:769:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:770:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:771:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:772:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:773:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:774:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:775:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:776:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:777:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:778:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:779:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:780:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:781:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:782:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:783:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:784:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:785:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:786:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:787:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:788:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:789:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:790:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:791:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:792:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:793:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:794:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:795:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:796:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:797:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:798:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:799:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:800:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:801:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:802:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:803:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:804:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:805:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:806:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:807:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:808:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:809:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:810:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:811:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:812:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:813:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:814:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:815:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:816:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:817:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:818:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:819:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:820:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:821:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:822:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:823:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:824:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:825:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:826:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:827:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:828:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:829:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:830:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:90:0x0105  */
    /* JADX WARN: Code duplicated, block: B:91:0x0107  */
    /* JADX WARN: Code duplicated, block: B:94:0x0110  */
    /* JADX WARN: Code duplicated, block: B:96:0x0114  */
    /* JADX WARN: Code duplicated, block: B:98:0x0118 A[Catch: all -> 0x08be, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x08be, blocks: (B:7:0x000f, B:9:0x0013, B:11:0x0021, B:664:0x08b9, B:52:0x0092, B:55:0x009d, B:98:0x0118, B:667:0x08c0), top: B:672:0x000f }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static boolean D0(String str) {
        String str2;
        byte b5;
        String str3;
        byte b6;
        boolean z4 = false;
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (k.class) {
            try {
                if (!f9127K1) {
                    int i4 = Build.VERSION.SDK_INT;
                    byte b7 = 28;
                    if (i4 <= 28) {
                        String str4 = Build.DEVICE;
                        str4.getClass();
                        switch (str4.hashCode()) {
                            case -1339091551:
                                b6 = !str4.equals("dangal") ? (byte) -1 : (byte) 0;
                                break;
                            case -1220081023:
                                b6 = !str4.equals("dangalFHD") ? (byte) -1 : (byte) 1;
                                break;
                            case -1220066608:
                                b6 = !str4.equals("dangalUHD") ? (byte) -1 : (byte) 2;
                                break;
                            case -1012436106:
                                b6 = !str4.equals("oneday") ? (byte) -1 : (byte) 3;
                                break;
                            case -760312546:
                                b6 = !str4.equals("aquaman") ? (byte) -1 : (byte) 4;
                                break;
                            case -64886864:
                                b6 = !str4.equals("magnolia") ? (byte) -1 : (byte) 5;
                                break;
                            case 3415681:
                                b6 = !str4.equals("once") ? (byte) -1 : (byte) 6;
                                break;
                            case 825323514:
                                b6 = !str4.equals("machuca") ? (byte) -1 : (byte) 7;
                                break;
                            default:
                                b6 = -1;
                                break;
                        }
                        switch (b6) {
                            default:
                                if (i4 <= 27 || !"HWEML".equals(Build.DEVICE)) {
                                    str2 = Build.MODEL;
                                    str2.getClass();
                                    switch (str2.hashCode()) {
                                        case -349662828:
                                            if (!str2.equals("AFTJMST12")) {
                                                b5 = 0;
                                            } else {
                                                b5 = -1;
                                            }
                                            break;
                                        case -321033677:
                                            if (!str2.equals("AFTKMST12")) {
                                                b5 = 1;
                                            } else {
                                                b5 = -1;
                                            }
                                            break;
                                        case 2006354:
                                            if (!str2.equals("AFTA")) {
                                                b5 = 2;
                                            } else {
                                                b5 = -1;
                                            }
                                            break;
                                        case 2006367:
                                            if (!str2.equals("AFTN")) {
                                                b5 = 3;
                                            } else {
                                                b5 = -1;
                                            }
                                            break;
                                        case 2006371:
                                            if (!str2.equals("AFTR")) {
                                                b5 = 4;
                                            } else {
                                                b5 = -1;
                                            }
                                            break;
                                        case 1785421873:
                                            if (!str2.equals("AFTEU011")) {
                                                b5 = 5;
                                            } else {
                                                b5 = -1;
                                            }
                                            break;
                                        case 1785421876:
                                            if (!str2.equals("AFTEU014")) {
                                                b5 = 6;
                                            } else {
                                                b5 = -1;
                                            }
                                            break;
                                        case 1798172390:
                                            if (!str2.equals("AFTSO001")) {
                                                b5 = 7;
                                            } else {
                                                b5 = -1;
                                            }
                                            break;
                                        case 2119412532:
                                            if (!str2.equals("AFTEUFF014")) {
                                                b5 = 8;
                                            } else {
                                                b5 = -1;
                                            }
                                            break;
                                        default:
                                            b5 = -1;
                                            break;
                                    }
                                    switch (b5) {
                                        default:
                                            if (i4 <= 26) {
                                                str3 = Build.DEVICE;
                                                str3.getClass();
                                                switch (str3.hashCode()) {
                                                    case -2144781245:
                                                        if (!str3.equals("GIONEE_SWW1609")) {
                                                            b7 = 0;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -2144781185:
                                                        if (!str3.equals("GIONEE_SWW1627")) {
                                                            b7 = 1;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -2144781160:
                                                        if (!str3.equals("GIONEE_SWW1631")) {
                                                            b7 = 2;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -2097309513:
                                                        if (!str3.equals("K50a40")) {
                                                            b7 = 3;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -2022874474:
                                                        if (!str3.equals("CP8676_I02")) {
                                                            b7 = 4;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -1978993182:
                                                        if (!str3.equals("NX541J")) {
                                                            b7 = 5;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -1978990237:
                                                        if (!str3.equals("NX573J")) {
                                                            b7 = 6;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -1936688988:
                                                        if (!str3.equals("PGN528")) {
                                                            b7 = 7;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -1936688066:
                                                        if (!str3.equals("PGN610")) {
                                                            b7 = 8;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -1936688065:
                                                        if (!str3.equals("PGN611")) {
                                                            b7 = 9;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -1931988508:
                                                        if (!str3.equals("AquaPowerM")) {
                                                            b7 = 10;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -1885099851:
                                                        if (!str3.equals("RAIJIN")) {
                                                            b7 = 11;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -1696512866:
                                                        if (!str3.equals("XT1663")) {
                                                            b7 = 12;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -1680025915:
                                                        if (!str3.equals("ComioS1")) {
                                                            b7 = 13;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -1615810839:
                                                        if (!str3.equals("Phantom6")) {
                                                            b7 = 14;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -1600724499:
                                                        if (!str3.equals("pacificrim")) {
                                                            b7 = 15;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -1554255044:
                                                        if (!str3.equals("vernee_M5")) {
                                                            b7 = 16;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -1481772737:
                                                        if (!str3.equals("panell_dl")) {
                                                            b7 = 17;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -1481772730:
                                                        if (!str3.equals("panell_ds")) {
                                                            b7 = 18;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -1481772729:
                                                        if (!str3.equals("panell_dt")) {
                                                            b7 = 19;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -1320080169:
                                                        if (!str3.equals("GiONEE_GBL7319")) {
                                                            b7 = 20;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -1217592143:
                                                        if (!str3.equals("BRAVIA_ATV2")) {
                                                            b7 = 21;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -1180384755:
                                                        if (!str3.equals("iris60")) {
                                                            b7 = 22;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -1139198265:
                                                        if (!str3.equals("Slate_Pro")) {
                                                            b7 = 23;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -1052835013:
                                                        if (!str3.equals("namath")) {
                                                            b7 = 24;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -993250464:
                                                        if (!str3.equals("A10-70F")) {
                                                            b7 = 25;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -993250458:
                                                        if (!str3.equals("A10-70L")) {
                                                            b7 = 26;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -965403638:
                                                        if (!str3.equals("s905x018")) {
                                                            b7 = 27;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -958336948:
                                                        if (!str3.equals("ELUGA_Ray_X")) {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -879245230:
                                                        if (!str3.equals("tcl_eu")) {
                                                            b7 = 29;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -842500323:
                                                        if (!str3.equals("nicklaus_f")) {
                                                            b7 = 30;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -821392978:
                                                        if (!str3.equals("A7000-a")) {
                                                            b7 = 31;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -797483286:
                                                        if (!str3.equals("SVP-DTV15")) {
                                                            b7 = 32;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -794946968:
                                                        if (!str3.equals("watson")) {
                                                            b7 = 33;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -788334647:
                                                        if (!str3.equals("whyred")) {
                                                            b7 = 34;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -782144577:
                                                        if (!str3.equals("OnePlus5T")) {
                                                            b7 = 35;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -575125681:
                                                        if (!str3.equals("GiONEE_CBL7513")) {
                                                            b7 = 36;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -521118391:
                                                        if (!str3.equals("GIONEE_GBL7360")) {
                                                            b7 = 37;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -430914369:
                                                        if (!str3.equals("Pixi4-7_3G")) {
                                                            b7 = 38;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -290434366:
                                                        if (!str3.equals("taido_row")) {
                                                            b7 = 39;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -282781963:
                                                        if (!str3.equals("BLACK-1X")) {
                                                            b7 = 40;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -277133239:
                                                        if (!str3.equals("Z12_PRO")) {
                                                            b7 = 41;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -173639913:
                                                        if (!str3.equals("ELUGA_A3_Pro")) {
                                                            b7 = 42;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case -56598463:
                                                        if (!str3.equals("woods_fn")) {
                                                            b7 = 43;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 2126:
                                                        if (!str3.equals("C1")) {
                                                            b7 = 44;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 2564:
                                                        if (!str3.equals("Q5")) {
                                                            b7 = 45;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 2715:
                                                        if (!str3.equals("V1")) {
                                                            b7 = 46;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 2719:
                                                        if (!str3.equals("V5")) {
                                                            b7 = 47;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 3091:
                                                        if (!str3.equals("b5")) {
                                                            b7 = 48;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 3483:
                                                        if (!str3.equals("mh")) {
                                                            b7 = 49;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 73405:
                                                        if (!str3.equals("JGZ")) {
                                                            b7 = 50;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 75537:
                                                        if (!str3.equals("M04")) {
                                                            b7 = 51;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 75739:
                                                        if (!str3.equals("M5c")) {
                                                            b7 = 52;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 76779:
                                                        if (!str3.equals("MX6")) {
                                                            b7 = 53;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 78669:
                                                        if (!str3.equals("P85")) {
                                                            b7 = 54;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 79305:
                                                        if (!str3.equals("PLE")) {
                                                            b7 = 55;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 80618:
                                                        if (!str3.equals("QX1")) {
                                                            b7 = 56;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 88274:
                                                        if (!str3.equals("Z80")) {
                                                            b7 = 57;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 98846:
                                                        if (!str3.equals("cv1")) {
                                                            b7 = 58;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 98848:
                                                        if (!str3.equals("cv3")) {
                                                            b7 = 59;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 99329:
                                                        if (!str3.equals("deb")) {
                                                            b7 = 60;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 101481:
                                                        if (!str3.equals("flo")) {
                                                            b7 = 61;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 1513190:
                                                        if (!str3.equals("1601")) {
                                                            b7 = 62;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 1514184:
                                                        if (!str3.equals("1713")) {
                                                            b7 = 63;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 1514185:
                                                        if (!str3.equals("1714")) {
                                                            b7 = 64;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 2133089:
                                                        if (!str3.equals("F01H")) {
                                                            b7 = 65;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 2133091:
                                                        if (!str3.equals("F01J")) {
                                                            b7 = 66;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 2133120:
                                                        if (!str3.equals("F02H")) {
                                                            b7 = 67;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 2133151:
                                                        if (!str3.equals("F03H")) {
                                                            b7 = 68;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 2133182:
                                                        if (!str3.equals("F04H")) {
                                                            b7 = 69;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 2133184:
                                                        if (!str3.equals("F04J")) {
                                                            b7 = 70;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 2436959:
                                                        if (!str3.equals("P681")) {
                                                            b7 = 71;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 2463773:
                                                        if (!str3.equals("Q350")) {
                                                            b7 = 72;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 2464648:
                                                        if (!str3.equals("Q427")) {
                                                            b7 = 73;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 2689555:
                                                        if (!str3.equals("XE2X")) {
                                                            b7 = 74;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 3154429:
                                                        if (!str3.equals("fugu")) {
                                                            b7 = 75;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 3284551:
                                                        if (!str3.equals("kate")) {
                                                            b7 = 76;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 3351335:
                                                        if (!str3.equals("mido")) {
                                                            b7 = 77;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 3386211:
                                                        if (!str3.equals("p212")) {
                                                            b7 = 78;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 41325051:
                                                        if (!str3.equals("MEIZU_M5")) {
                                                            b7 = 79;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 51349633:
                                                        if (!str3.equals("601LV")) {
                                                            b7 = 80;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 51350594:
                                                        if (!str3.equals("602LV")) {
                                                            b7 = 81;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 55178625:
                                                        if (!str3.equals("Aura_Note_2")) {
                                                            b7 = 82;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 61542055:
                                                        if (!str3.equals("A1601")) {
                                                            b7 = 83;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 65355429:
                                                        if (!str3.equals("E5643")) {
                                                            b7 = 84;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 66214468:
                                                        if (!str3.equals("F3111")) {
                                                            b7 = 85;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 66214470:
                                                        if (!str3.equals("F3113")) {
                                                            b7 = 86;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 66214473:
                                                        if (!str3.equals("F3116")) {
                                                            b7 = 87;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 66215429:
                                                        if (!str3.equals("F3211")) {
                                                            b7 = 88;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 66215431:
                                                        if (!str3.equals("F3213")) {
                                                            b7 = 89;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 66215433:
                                                        if (!str3.equals("F3215")) {
                                                            b7 = 90;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 66216390:
                                                        if (!str3.equals("F3311")) {
                                                            b7 = 91;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 76402249:
                                                        if (!str3.equals("PRO7S")) {
                                                            b7 = 92;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 76404105:
                                                        if (!str3.equals("Q4260")) {
                                                            b7 = 93;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 76404911:
                                                        if (!str3.equals("Q4310")) {
                                                            b7 = 94;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 80963634:
                                                        if (!str3.equals("V23GB")) {
                                                            b7 = 95;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 82882791:
                                                        if (!str3.equals("X3_HK")) {
                                                            b7 = 96;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 98715550:
                                                        if (!str3.equals("i9031")) {
                                                            b7 = 97;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 101370885:
                                                        if (!str3.equals("l5460")) {
                                                            b7 = 98;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 102844228:
                                                        if (!str3.equals("le_x6")) {
                                                            b7 = 99;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 165221241:
                                                        if (!str3.equals("A2016a40")) {
                                                            b7 = 100;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 182191441:
                                                        if (!str3.equals("CPY83_I00")) {
                                                            b7 = 101;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 245388979:
                                                        if (!str3.equals("marino_f")) {
                                                            b7 = 102;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 287431619:
                                                        if (!str3.equals("griffin")) {
                                                            b7 = 103;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 307593612:
                                                        if (!str3.equals("A7010a48")) {
                                                            b7 = 104;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 308517133:
                                                        if (!str3.equals("A7020a48")) {
                                                            b7 = 105;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 316215098:
                                                        if (!str3.equals("TB3-730F")) {
                                                            b7 = 106;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 316215116:
                                                        if (!str3.equals("TB3-730X")) {
                                                            b7 = 107;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 316246811:
                                                        if (!str3.equals("TB3-850F")) {
                                                            b7 = 108;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 316246818:
                                                        if (!str3.equals("TB3-850M")) {
                                                            b7 = 109;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 407160593:
                                                        if (!str3.equals("Pixi5-10_4G")) {
                                                            b7 = 110;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 507412548:
                                                        if (!str3.equals("QM16XE_U")) {
                                                            b7 = 111;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 793982701:
                                                        if (!str3.equals("GIONEE_WBL5708")) {
                                                            b7 = 112;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 794038622:
                                                        if (!str3.equals("GIONEE_WBL7365")) {
                                                            b7 = 113;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 794040393:
                                                        if (!str3.equals("GIONEE_WBL7519")) {
                                                            b7 = 114;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 835649806:
                                                        if (!str3.equals("manning")) {
                                                            b7 = 115;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 917340916:
                                                        if (!str3.equals("A7000plus")) {
                                                            b7 = 116;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 958008161:
                                                        if (!str3.equals("j2xlteins")) {
                                                            b7 = 117;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 1060579533:
                                                        if (!str3.equals("panell_d")) {
                                                            b7 = 118;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 1150207623:
                                                        if (!str3.equals("LS-5017")) {
                                                            b7 = 119;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 1176899427:
                                                        if (!str3.equals("itel_S41")) {
                                                            b7 = 120;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 1280332038:
                                                        if (!str3.equals("hwALE-H")) {
                                                            b7 = 121;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 1306947716:
                                                        if (!str3.equals("EverStar_S")) {
                                                            b7 = 122;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 1349174697:
                                                        if (!str3.equals("htc_e56ml_dtul")) {
                                                            b7 = 123;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 1522194893:
                                                        if (!str3.equals("woods_f")) {
                                                            b7 = 124;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 1691543273:
                                                        if (!str3.equals("CPH1609")) {
                                                            b7 = 125;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 1691544261:
                                                        if (!str3.equals("CPH1715")) {
                                                            b7 = 126;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 1709443163:
                                                        if (!str3.equals("iball8735_9806")) {
                                                            b7 = 127;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 1865889110:
                                                        if (!str3.equals("santoni")) {
                                                            b7 = 128;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 1906253259:
                                                        if (!str3.equals("PB2-670M")) {
                                                            b7 = 129;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 1977196784:
                                                        if (!str3.equals("Infinix-X572")) {
                                                            b7 = 130;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 2006372676:
                                                        if (!str3.equals("BRAVIA_ATV3_4K")) {
                                                            b7 = 131;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 2019281702:
                                                        if (!str3.equals("DM-01K")) {
                                                            b7 = 132;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 2029784656:
                                                        if (!str3.equals("HWBLN-H")) {
                                                            b7 = 133;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 2030379515:
                                                        if (!str3.equals("HWCAM-H")) {
                                                            b7 = 134;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 2033393791:
                                                        if (!str3.equals("ASUS_X00AD_2")) {
                                                            b7 = 135;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 2047190025:
                                                        if (!str3.equals("ELUGA_Note")) {
                                                            b7 = 136;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 2047252157:
                                                        if (!str3.equals("ELUGA_Prim")) {
                                                            b7 = 137;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 2048319463:
                                                        if (!str3.equals("HWVNS-H")) {
                                                            b7 = 138;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    case 2048855701:
                                                        if (!str3.equals("HWWAS-H")) {
                                                            b7 = 139;
                                                        } else {
                                                            b7 = -1;
                                                        }
                                                        break;
                                                    default:
                                                        b7 = -1;
                                                        break;
                                                }
                                                switch (b7) {
                                                    default:
                                                        if (str2.equals("JSN-L21")) {
                                                        }
                                                    case 0:
                                                    case 1:
                                                    case 2:
                                                    case 3:
                                                    case 4:
                                                    case j.STRING_FIELD_NUMBER /* 5 */:
                                                    case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                                    case j.DOUBLE_FIELD_NUMBER /* 7 */:
                                                    case 8:
                                                    case 9:
                                                    case 10:
                                                    case 11:
                                                    case 12:
                                                    case 13:
                                                    case 14:
                                                    case SentryLockReason.ANY /* 15 */:
                                                    case 16:
                                                    case 17:
                                                    case 18:
                                                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                                                    case 20:
                                                    case 21:
                                                    case 22:
                                                    case 23:
                                                    case 24:
                                                    case 25:
                                                    case 26:
                                                    case 27:
                                                    case 28:
                                                    case 29:
                                                    case 30:
                                                    case 31:
                                                    case 32:
                                                    case 33:
                                                    case 34:
                                                    case 35:
                                                    case 36:
                                                    case 37:
                                                    case 38:
                                                    case 39:
                                                    case 40:
                                                    case 41:
                                                    case 42:
                                                    case 43:
                                                    case 44:
                                                    case 45:
                                                    case 46:
                                                    case 47:
                                                    case 48:
                                                    case 49:
                                                    case 50:
                                                    case 51:
                                                    case 52:
                                                    case 53:
                                                    case 54:
                                                    case 55:
                                                    case 56:
                                                    case 57:
                                                    case 58:
                                                    case 59:
                                                    case 60:
                                                    case 61:
                                                    case 62:
                                                    case 63:
                                                    case 64:
                                                    case 65:
                                                    case 66:
                                                    case 67:
                                                    case 68:
                                                    case 69:
                                                    case 70:
                                                    case 71:
                                                    case 72:
                                                    case 73:
                                                    case 74:
                                                    case 75:
                                                    case 76:
                                                    case 77:
                                                    case 78:
                                                    case 79:
                                                    case 80:
                                                    case 81:
                                                    case 82:
                                                    case 83:
                                                    case 84:
                                                    case 85:
                                                    case 86:
                                                    case 87:
                                                    case 88:
                                                    case 89:
                                                    case 90:
                                                    case 91:
                                                    case 92:
                                                    case 93:
                                                    case 94:
                                                    case 95:
                                                    case 96:
                                                    case 97:
                                                    case 98:
                                                    case 99:
                                                    case LoggerBatchProcessor.MAX_BATCH_SIZE /* 100 */:
                                                    case 101:
                                                    case 102:
                                                    case 103:
                                                    case 104:
                                                    case 105:
                                                    case 106:
                                                    case 107:
                                                    case 108:
                                                    case 109:
                                                    case 110:
                                                    case 111:
                                                    case 112:
                                                    case 113:
                                                    case 114:
                                                    case 115:
                                                    case 116:
                                                    case 117:
                                                    case 118:
                                                    case 119:
                                                    case 120:
                                                    case 121:
                                                    case 122:
                                                    case 123:
                                                    case 124:
                                                    case 125:
                                                    case 126:
                                                    case 127:
                                                    case 128:
                                                    case 129:
                                                    case 130:
                                                    case 131:
                                                    case 132:
                                                    case 133:
                                                    case 134:
                                                    case 135:
                                                    case 136:
                                                    case 137:
                                                    case 138:
                                                    case 139:
                                                        z4 = true;
                                                        break;
                                                }
                                            }
                                        case 0:
                                        case 1:
                                        case 2:
                                        case 3:
                                        case 4:
                                        case j.STRING_FIELD_NUMBER /* 5 */:
                                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                                        case 8:
                                            z4 = true;
                                            break;
                                    }
                                }
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case j.STRING_FIELD_NUMBER /* 5 */:
                            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                                z4 = true;
                                break;
                        }
                    } else if (i4 <= 27) {
                        str2 = Build.MODEL;
                        str2.getClass();
                        switch (str2.hashCode()) {
                            case -349662828:
                                if (!str2.equals("AFTJMST12")) {
                                    b5 = 0;
                                } else {
                                    b5 = -1;
                                }
                                break;
                            case -321033677:
                                if (!str2.equals("AFTKMST12")) {
                                    b5 = 1;
                                } else {
                                    b5 = -1;
                                }
                                break;
                            case 2006354:
                                if (!str2.equals("AFTA")) {
                                    b5 = 2;
                                } else {
                                    b5 = -1;
                                }
                                break;
                            case 2006367:
                                if (!str2.equals("AFTN")) {
                                    b5 = 3;
                                } else {
                                    b5 = -1;
                                }
                                break;
                            case 2006371:
                                if (!str2.equals("AFTR")) {
                                    b5 = 4;
                                } else {
                                    b5 = -1;
                                }
                                break;
                            case 1785421873:
                                if (!str2.equals("AFTEU011")) {
                                    b5 = 5;
                                } else {
                                    b5 = -1;
                                }
                                break;
                            case 1785421876:
                                if (!str2.equals("AFTEU014")) {
                                    b5 = 6;
                                } else {
                                    b5 = -1;
                                }
                                break;
                            case 1798172390:
                                if (!str2.equals("AFTSO001")) {
                                    b5 = 7;
                                } else {
                                    b5 = -1;
                                }
                                break;
                            case 2119412532:
                                if (!str2.equals("AFTEUFF014")) {
                                    b5 = 8;
                                } else {
                                    b5 = -1;
                                }
                                break;
                            default:
                                b5 = -1;
                                break;
                        }
                        switch (b5) {
                            default:
                                if (i4 <= 26) {
                                    str3 = Build.DEVICE;
                                    str3.getClass();
                                    switch (str3.hashCode()) {
                                        case -2144781245:
                                            if (!str3.equals("GIONEE_SWW1609")) {
                                                b7 = 0;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -2144781185:
                                            if (!str3.equals("GIONEE_SWW1627")) {
                                                b7 = 1;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -2144781160:
                                            if (!str3.equals("GIONEE_SWW1631")) {
                                                b7 = 2;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -2097309513:
                                            if (!str3.equals("K50a40")) {
                                                b7 = 3;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -2022874474:
                                            if (!str3.equals("CP8676_I02")) {
                                                b7 = 4;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -1978993182:
                                            if (!str3.equals("NX541J")) {
                                                b7 = 5;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -1978990237:
                                            if (!str3.equals("NX573J")) {
                                                b7 = 6;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -1936688988:
                                            if (!str3.equals("PGN528")) {
                                                b7 = 7;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -1936688066:
                                            if (!str3.equals("PGN610")) {
                                                b7 = 8;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -1936688065:
                                            if (!str3.equals("PGN611")) {
                                                b7 = 9;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -1931988508:
                                            if (!str3.equals("AquaPowerM")) {
                                                b7 = 10;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -1885099851:
                                            if (!str3.equals("RAIJIN")) {
                                                b7 = 11;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -1696512866:
                                            if (!str3.equals("XT1663")) {
                                                b7 = 12;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -1680025915:
                                            if (!str3.equals("ComioS1")) {
                                                b7 = 13;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -1615810839:
                                            if (!str3.equals("Phantom6")) {
                                                b7 = 14;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -1600724499:
                                            if (!str3.equals("pacificrim")) {
                                                b7 = 15;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -1554255044:
                                            if (!str3.equals("vernee_M5")) {
                                                b7 = 16;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -1481772737:
                                            if (!str3.equals("panell_dl")) {
                                                b7 = 17;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -1481772730:
                                            if (!str3.equals("panell_ds")) {
                                                b7 = 18;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -1481772729:
                                            if (!str3.equals("panell_dt")) {
                                                b7 = 19;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -1320080169:
                                            if (!str3.equals("GiONEE_GBL7319")) {
                                                b7 = 20;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -1217592143:
                                            if (!str3.equals("BRAVIA_ATV2")) {
                                                b7 = 21;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -1180384755:
                                            if (!str3.equals("iris60")) {
                                                b7 = 22;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -1139198265:
                                            if (!str3.equals("Slate_Pro")) {
                                                b7 = 23;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -1052835013:
                                            if (!str3.equals("namath")) {
                                                b7 = 24;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -993250464:
                                            if (!str3.equals("A10-70F")) {
                                                b7 = 25;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -993250458:
                                            if (!str3.equals("A10-70L")) {
                                                b7 = 26;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -965403638:
                                            if (!str3.equals("s905x018")) {
                                                b7 = 27;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -958336948:
                                            if (!str3.equals("ELUGA_Ray_X")) {
                                                b7 = -1;
                                            }
                                            break;
                                        case -879245230:
                                            if (!str3.equals("tcl_eu")) {
                                                b7 = 29;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -842500323:
                                            if (!str3.equals("nicklaus_f")) {
                                                b7 = 30;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -821392978:
                                            if (!str3.equals("A7000-a")) {
                                                b7 = 31;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -797483286:
                                            if (!str3.equals("SVP-DTV15")) {
                                                b7 = 32;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -794946968:
                                            if (!str3.equals("watson")) {
                                                b7 = 33;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -788334647:
                                            if (!str3.equals("whyred")) {
                                                b7 = 34;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -782144577:
                                            if (!str3.equals("OnePlus5T")) {
                                                b7 = 35;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -575125681:
                                            if (!str3.equals("GiONEE_CBL7513")) {
                                                b7 = 36;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -521118391:
                                            if (!str3.equals("GIONEE_GBL7360")) {
                                                b7 = 37;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -430914369:
                                            if (!str3.equals("Pixi4-7_3G")) {
                                                b7 = 38;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -290434366:
                                            if (!str3.equals("taido_row")) {
                                                b7 = 39;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -282781963:
                                            if (!str3.equals("BLACK-1X")) {
                                                b7 = 40;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -277133239:
                                            if (!str3.equals("Z12_PRO")) {
                                                b7 = 41;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -173639913:
                                            if (!str3.equals("ELUGA_A3_Pro")) {
                                                b7 = 42;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case -56598463:
                                            if (!str3.equals("woods_fn")) {
                                                b7 = 43;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 2126:
                                            if (!str3.equals("C1")) {
                                                b7 = 44;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 2564:
                                            if (!str3.equals("Q5")) {
                                                b7 = 45;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 2715:
                                            if (!str3.equals("V1")) {
                                                b7 = 46;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 2719:
                                            if (!str3.equals("V5")) {
                                                b7 = 47;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 3091:
                                            if (!str3.equals("b5")) {
                                                b7 = 48;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 3483:
                                            if (!str3.equals("mh")) {
                                                b7 = 49;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 73405:
                                            if (!str3.equals("JGZ")) {
                                                b7 = 50;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 75537:
                                            if (!str3.equals("M04")) {
                                                b7 = 51;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 75739:
                                            if (!str3.equals("M5c")) {
                                                b7 = 52;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 76779:
                                            if (!str3.equals("MX6")) {
                                                b7 = 53;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 78669:
                                            if (!str3.equals("P85")) {
                                                b7 = 54;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 79305:
                                            if (!str3.equals("PLE")) {
                                                b7 = 55;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 80618:
                                            if (!str3.equals("QX1")) {
                                                b7 = 56;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 88274:
                                            if (!str3.equals("Z80")) {
                                                b7 = 57;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 98846:
                                            if (!str3.equals("cv1")) {
                                                b7 = 58;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 98848:
                                            if (!str3.equals("cv3")) {
                                                b7 = 59;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 99329:
                                            if (!str3.equals("deb")) {
                                                b7 = 60;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 101481:
                                            if (!str3.equals("flo")) {
                                                b7 = 61;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 1513190:
                                            if (!str3.equals("1601")) {
                                                b7 = 62;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 1514184:
                                            if (!str3.equals("1713")) {
                                                b7 = 63;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 1514185:
                                            if (!str3.equals("1714")) {
                                                b7 = 64;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 2133089:
                                            if (!str3.equals("F01H")) {
                                                b7 = 65;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 2133091:
                                            if (!str3.equals("F01J")) {
                                                b7 = 66;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 2133120:
                                            if (!str3.equals("F02H")) {
                                                b7 = 67;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 2133151:
                                            if (!str3.equals("F03H")) {
                                                b7 = 68;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 2133182:
                                            if (!str3.equals("F04H")) {
                                                b7 = 69;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 2133184:
                                            if (!str3.equals("F04J")) {
                                                b7 = 70;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 2436959:
                                            if (!str3.equals("P681")) {
                                                b7 = 71;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 2463773:
                                            if (!str3.equals("Q350")) {
                                                b7 = 72;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 2464648:
                                            if (!str3.equals("Q427")) {
                                                b7 = 73;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 2689555:
                                            if (!str3.equals("XE2X")) {
                                                b7 = 74;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 3154429:
                                            if (!str3.equals("fugu")) {
                                                b7 = 75;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 3284551:
                                            if (!str3.equals("kate")) {
                                                b7 = 76;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 3351335:
                                            if (!str3.equals("mido")) {
                                                b7 = 77;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 3386211:
                                            if (!str3.equals("p212")) {
                                                b7 = 78;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 41325051:
                                            if (!str3.equals("MEIZU_M5")) {
                                                b7 = 79;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 51349633:
                                            if (!str3.equals("601LV")) {
                                                b7 = 80;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 51350594:
                                            if (!str3.equals("602LV")) {
                                                b7 = 81;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 55178625:
                                            if (!str3.equals("Aura_Note_2")) {
                                                b7 = 82;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 61542055:
                                            if (!str3.equals("A1601")) {
                                                b7 = 83;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 65355429:
                                            if (!str3.equals("E5643")) {
                                                b7 = 84;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 66214468:
                                            if (!str3.equals("F3111")) {
                                                b7 = 85;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 66214470:
                                            if (!str3.equals("F3113")) {
                                                b7 = 86;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 66214473:
                                            if (!str3.equals("F3116")) {
                                                b7 = 87;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 66215429:
                                            if (!str3.equals("F3211")) {
                                                b7 = 88;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 66215431:
                                            if (!str3.equals("F3213")) {
                                                b7 = 89;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 66215433:
                                            if (!str3.equals("F3215")) {
                                                b7 = 90;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 66216390:
                                            if (!str3.equals("F3311")) {
                                                b7 = 91;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 76402249:
                                            if (!str3.equals("PRO7S")) {
                                                b7 = 92;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 76404105:
                                            if (!str3.equals("Q4260")) {
                                                b7 = 93;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 76404911:
                                            if (!str3.equals("Q4310")) {
                                                b7 = 94;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 80963634:
                                            if (!str3.equals("V23GB")) {
                                                b7 = 95;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 82882791:
                                            if (!str3.equals("X3_HK")) {
                                                b7 = 96;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 98715550:
                                            if (!str3.equals("i9031")) {
                                                b7 = 97;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 101370885:
                                            if (!str3.equals("l5460")) {
                                                b7 = 98;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 102844228:
                                            if (!str3.equals("le_x6")) {
                                                b7 = 99;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 165221241:
                                            if (!str3.equals("A2016a40")) {
                                                b7 = 100;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 182191441:
                                            if (!str3.equals("CPY83_I00")) {
                                                b7 = 101;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 245388979:
                                            if (!str3.equals("marino_f")) {
                                                b7 = 102;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 287431619:
                                            if (!str3.equals("griffin")) {
                                                b7 = 103;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 307593612:
                                            if (!str3.equals("A7010a48")) {
                                                b7 = 104;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 308517133:
                                            if (!str3.equals("A7020a48")) {
                                                b7 = 105;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 316215098:
                                            if (!str3.equals("TB3-730F")) {
                                                b7 = 106;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 316215116:
                                            if (!str3.equals("TB3-730X")) {
                                                b7 = 107;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 316246811:
                                            if (!str3.equals("TB3-850F")) {
                                                b7 = 108;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 316246818:
                                            if (!str3.equals("TB3-850M")) {
                                                b7 = 109;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 407160593:
                                            if (!str3.equals("Pixi5-10_4G")) {
                                                b7 = 110;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 507412548:
                                            if (!str3.equals("QM16XE_U")) {
                                                b7 = 111;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 793982701:
                                            if (!str3.equals("GIONEE_WBL5708")) {
                                                b7 = 112;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 794038622:
                                            if (!str3.equals("GIONEE_WBL7365")) {
                                                b7 = 113;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 794040393:
                                            if (!str3.equals("GIONEE_WBL7519")) {
                                                b7 = 114;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 835649806:
                                            if (!str3.equals("manning")) {
                                                b7 = 115;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 917340916:
                                            if (!str3.equals("A7000plus")) {
                                                b7 = 116;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 958008161:
                                            if (!str3.equals("j2xlteins")) {
                                                b7 = 117;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 1060579533:
                                            if (!str3.equals("panell_d")) {
                                                b7 = 118;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 1150207623:
                                            if (!str3.equals("LS-5017")) {
                                                b7 = 119;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 1176899427:
                                            if (!str3.equals("itel_S41")) {
                                                b7 = 120;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 1280332038:
                                            if (!str3.equals("hwALE-H")) {
                                                b7 = 121;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 1306947716:
                                            if (!str3.equals("EverStar_S")) {
                                                b7 = 122;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 1349174697:
                                            if (!str3.equals("htc_e56ml_dtul")) {
                                                b7 = 123;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 1522194893:
                                            if (!str3.equals("woods_f")) {
                                                b7 = 124;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 1691543273:
                                            if (!str3.equals("CPH1609")) {
                                                b7 = 125;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 1691544261:
                                            if (!str3.equals("CPH1715")) {
                                                b7 = 126;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 1709443163:
                                            if (!str3.equals("iball8735_9806")) {
                                                b7 = 127;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 1865889110:
                                            if (!str3.equals("santoni")) {
                                                b7 = 128;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 1906253259:
                                            if (!str3.equals("PB2-670M")) {
                                                b7 = 129;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 1977196784:
                                            if (!str3.equals("Infinix-X572")) {
                                                b7 = 130;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 2006372676:
                                            if (!str3.equals("BRAVIA_ATV3_4K")) {
                                                b7 = 131;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 2019281702:
                                            if (!str3.equals("DM-01K")) {
                                                b7 = 132;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 2029784656:
                                            if (!str3.equals("HWBLN-H")) {
                                                b7 = 133;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 2030379515:
                                            if (!str3.equals("HWCAM-H")) {
                                                b7 = 134;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 2033393791:
                                            if (!str3.equals("ASUS_X00AD_2")) {
                                                b7 = 135;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 2047190025:
                                            if (!str3.equals("ELUGA_Note")) {
                                                b7 = 136;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 2047252157:
                                            if (!str3.equals("ELUGA_Prim")) {
                                                b7 = 137;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 2048319463:
                                            if (!str3.equals("HWVNS-H")) {
                                                b7 = 138;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        case 2048855701:
                                            if (!str3.equals("HWWAS-H")) {
                                                b7 = 139;
                                            } else {
                                                b7 = -1;
                                            }
                                            break;
                                        default:
                                            b7 = -1;
                                            break;
                                    }
                                    switch (b7) {
                                        default:
                                            if (str2.equals("JSN-L21")) {
                                            }
                                        case 0:
                                        case 1:
                                        case 2:
                                        case 3:
                                        case 4:
                                        case j.STRING_FIELD_NUMBER /* 5 */:
                                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                                        case 8:
                                        case 9:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 13:
                                        case 14:
                                        case SentryLockReason.ANY /* 15 */:
                                        case 16:
                                        case 17:
                                        case 18:
                                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                                        case 20:
                                        case 21:
                                        case 22:
                                        case 23:
                                        case 24:
                                        case 25:
                                        case 26:
                                        case 27:
                                        case 28:
                                        case 29:
                                        case 30:
                                        case 31:
                                        case 32:
                                        case 33:
                                        case 34:
                                        case 35:
                                        case 36:
                                        case 37:
                                        case 38:
                                        case 39:
                                        case 40:
                                        case 41:
                                        case 42:
                                        case 43:
                                        case 44:
                                        case 45:
                                        case 46:
                                        case 47:
                                        case 48:
                                        case 49:
                                        case 50:
                                        case 51:
                                        case 52:
                                        case 53:
                                        case 54:
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case 60:
                                        case 61:
                                        case 62:
                                        case 63:
                                        case 64:
                                        case 65:
                                        case 66:
                                        case 67:
                                        case 68:
                                        case 69:
                                        case 70:
                                        case 71:
                                        case 72:
                                        case 73:
                                        case 74:
                                        case 75:
                                        case 76:
                                        case 77:
                                        case 78:
                                        case 79:
                                        case 80:
                                        case 81:
                                        case 82:
                                        case 83:
                                        case 84:
                                        case 85:
                                        case 86:
                                        case 87:
                                        case 88:
                                        case 89:
                                        case 90:
                                        case 91:
                                        case 92:
                                        case 93:
                                        case 94:
                                        case 95:
                                        case 96:
                                        case 97:
                                        case 98:
                                        case 99:
                                        case LoggerBatchProcessor.MAX_BATCH_SIZE /* 100 */:
                                        case 101:
                                        case 102:
                                        case 103:
                                        case 104:
                                        case 105:
                                        case 106:
                                        case 107:
                                        case 108:
                                        case 109:
                                        case 110:
                                        case 111:
                                        case 112:
                                        case 113:
                                        case 114:
                                        case 115:
                                        case 116:
                                        case 117:
                                        case 118:
                                        case 119:
                                        case 120:
                                        case 121:
                                        case 122:
                                        case 123:
                                        case 124:
                                        case 125:
                                        case 126:
                                        case 127:
                                        case 128:
                                        case 129:
                                        case 130:
                                        case 131:
                                        case 132:
                                        case 133:
                                        case 134:
                                        case 135:
                                        case 136:
                                        case 137:
                                        case 138:
                                        case 139:
                                            z4 = true;
                                            break;
                                    }
                                }
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case j.STRING_FIELD_NUMBER /* 5 */:
                            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            case 8:
                                z4 = true;
                                break;
                        }
                    } else {
                        str2 = Build.MODEL;
                        str2.getClass();
                        switch (str2.hashCode()) {
                            case -349662828:
                                if (!str2.equals("AFTJMST12")) {
                                    b5 = -1;
                                } else {
                                    b5 = 0;
                                }
                                break;
                            case -321033677:
                                if (!str2.equals("AFTKMST12")) {
                                    b5 = -1;
                                } else {
                                    b5 = 1;
                                }
                                break;
                            case 2006354:
                                if (!str2.equals("AFTA")) {
                                    b5 = -1;
                                } else {
                                    b5 = 2;
                                }
                                break;
                            case 2006367:
                                if (!str2.equals("AFTN")) {
                                    b5 = -1;
                                } else {
                                    b5 = 3;
                                }
                                break;
                            case 2006371:
                                if (!str2.equals("AFTR")) {
                                    b5 = -1;
                                } else {
                                    b5 = 4;
                                }
                                break;
                            case 1785421873:
                                if (!str2.equals("AFTEU011")) {
                                    b5 = -1;
                                } else {
                                    b5 = 5;
                                }
                                break;
                            case 1785421876:
                                if (!str2.equals("AFTEU014")) {
                                    b5 = -1;
                                } else {
                                    b5 = 6;
                                }
                                break;
                            case 1798172390:
                                if (!str2.equals("AFTSO001")) {
                                    b5 = -1;
                                } else {
                                    b5 = 7;
                                }
                                break;
                            case 2119412532:
                                if (!str2.equals("AFTEUFF014")) {
                                    b5 = -1;
                                } else {
                                    b5 = 8;
                                }
                                break;
                            default:
                                b5 = -1;
                                break;
                        }
                        switch (b5) {
                            default:
                                if (i4 <= 26) {
                                    str3 = Build.DEVICE;
                                    str3.getClass();
                                    switch (str3.hashCode()) {
                                        case -2144781245:
                                            if (!str3.equals("GIONEE_SWW1609")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 0;
                                            }
                                            break;
                                        case -2144781185:
                                            if (!str3.equals("GIONEE_SWW1627")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 1;
                                            }
                                            break;
                                        case -2144781160:
                                            if (!str3.equals("GIONEE_SWW1631")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 2;
                                            }
                                            break;
                                        case -2097309513:
                                            if (!str3.equals("K50a40")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 3;
                                            }
                                            break;
                                        case -2022874474:
                                            if (!str3.equals("CP8676_I02")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 4;
                                            }
                                            break;
                                        case -1978993182:
                                            if (!str3.equals("NX541J")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 5;
                                            }
                                            break;
                                        case -1978990237:
                                            if (!str3.equals("NX573J")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 6;
                                            }
                                            break;
                                        case -1936688988:
                                            if (!str3.equals("PGN528")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 7;
                                            }
                                            break;
                                        case -1936688066:
                                            if (!str3.equals("PGN610")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 8;
                                            }
                                            break;
                                        case -1936688065:
                                            if (!str3.equals("PGN611")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 9;
                                            }
                                            break;
                                        case -1931988508:
                                            if (!str3.equals("AquaPowerM")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 10;
                                            }
                                            break;
                                        case -1885099851:
                                            if (!str3.equals("RAIJIN")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 11;
                                            }
                                            break;
                                        case -1696512866:
                                            if (!str3.equals("XT1663")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 12;
                                            }
                                            break;
                                        case -1680025915:
                                            if (!str3.equals("ComioS1")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 13;
                                            }
                                            break;
                                        case -1615810839:
                                            if (!str3.equals("Phantom6")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 14;
                                            }
                                            break;
                                        case -1600724499:
                                            if (!str3.equals("pacificrim")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 15;
                                            }
                                            break;
                                        case -1554255044:
                                            if (!str3.equals("vernee_M5")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 16;
                                            }
                                            break;
                                        case -1481772737:
                                            if (!str3.equals("panell_dl")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 17;
                                            }
                                            break;
                                        case -1481772730:
                                            if (!str3.equals("panell_ds")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 18;
                                            }
                                            break;
                                        case -1481772729:
                                            if (!str3.equals("panell_dt")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 19;
                                            }
                                            break;
                                        case -1320080169:
                                            if (!str3.equals("GiONEE_GBL7319")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 20;
                                            }
                                            break;
                                        case -1217592143:
                                            if (!str3.equals("BRAVIA_ATV2")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 21;
                                            }
                                            break;
                                        case -1180384755:
                                            if (!str3.equals("iris60")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 22;
                                            }
                                            break;
                                        case -1139198265:
                                            if (!str3.equals("Slate_Pro")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 23;
                                            }
                                            break;
                                        case -1052835013:
                                            if (!str3.equals("namath")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 24;
                                            }
                                            break;
                                        case -993250464:
                                            if (!str3.equals("A10-70F")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 25;
                                            }
                                            break;
                                        case -993250458:
                                            if (!str3.equals("A10-70L")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 26;
                                            }
                                            break;
                                        case -965403638:
                                            if (!str3.equals("s905x018")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 27;
                                            }
                                            break;
                                        case -958336948:
                                            if (!str3.equals("ELUGA_Ray_X")) {
                                                b7 = -1;
                                            }
                                            break;
                                        case -879245230:
                                            if (!str3.equals("tcl_eu")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 29;
                                            }
                                            break;
                                        case -842500323:
                                            if (!str3.equals("nicklaus_f")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 30;
                                            }
                                            break;
                                        case -821392978:
                                            if (!str3.equals("A7000-a")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 31;
                                            }
                                            break;
                                        case -797483286:
                                            if (!str3.equals("SVP-DTV15")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 32;
                                            }
                                            break;
                                        case -794946968:
                                            if (!str3.equals("watson")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 33;
                                            }
                                            break;
                                        case -788334647:
                                            if (!str3.equals("whyred")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 34;
                                            }
                                            break;
                                        case -782144577:
                                            if (!str3.equals("OnePlus5T")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 35;
                                            }
                                            break;
                                        case -575125681:
                                            if (!str3.equals("GiONEE_CBL7513")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 36;
                                            }
                                            break;
                                        case -521118391:
                                            if (!str3.equals("GIONEE_GBL7360")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 37;
                                            }
                                            break;
                                        case -430914369:
                                            if (!str3.equals("Pixi4-7_3G")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 38;
                                            }
                                            break;
                                        case -290434366:
                                            if (!str3.equals("taido_row")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 39;
                                            }
                                            break;
                                        case -282781963:
                                            if (!str3.equals("BLACK-1X")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 40;
                                            }
                                            break;
                                        case -277133239:
                                            if (!str3.equals("Z12_PRO")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 41;
                                            }
                                            break;
                                        case -173639913:
                                            if (!str3.equals("ELUGA_A3_Pro")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 42;
                                            }
                                            break;
                                        case -56598463:
                                            if (!str3.equals("woods_fn")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 43;
                                            }
                                            break;
                                        case 2126:
                                            if (!str3.equals("C1")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 44;
                                            }
                                            break;
                                        case 2564:
                                            if (!str3.equals("Q5")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 45;
                                            }
                                            break;
                                        case 2715:
                                            if (!str3.equals("V1")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 46;
                                            }
                                            break;
                                        case 2719:
                                            if (!str3.equals("V5")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 47;
                                            }
                                            break;
                                        case 3091:
                                            if (!str3.equals("b5")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 48;
                                            }
                                            break;
                                        case 3483:
                                            if (!str3.equals("mh")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 49;
                                            }
                                            break;
                                        case 73405:
                                            if (!str3.equals("JGZ")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 50;
                                            }
                                            break;
                                        case 75537:
                                            if (!str3.equals("M04")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 51;
                                            }
                                            break;
                                        case 75739:
                                            if (!str3.equals("M5c")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 52;
                                            }
                                            break;
                                        case 76779:
                                            if (!str3.equals("MX6")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 53;
                                            }
                                            break;
                                        case 78669:
                                            if (!str3.equals("P85")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 54;
                                            }
                                            break;
                                        case 79305:
                                            if (!str3.equals("PLE")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 55;
                                            }
                                            break;
                                        case 80618:
                                            if (!str3.equals("QX1")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 56;
                                            }
                                            break;
                                        case 88274:
                                            if (!str3.equals("Z80")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 57;
                                            }
                                            break;
                                        case 98846:
                                            if (!str3.equals("cv1")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 58;
                                            }
                                            break;
                                        case 98848:
                                            if (!str3.equals("cv3")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 59;
                                            }
                                            break;
                                        case 99329:
                                            if (!str3.equals("deb")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 60;
                                            }
                                            break;
                                        case 101481:
                                            if (!str3.equals("flo")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 61;
                                            }
                                            break;
                                        case 1513190:
                                            if (!str3.equals("1601")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 62;
                                            }
                                            break;
                                        case 1514184:
                                            if (!str3.equals("1713")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 63;
                                            }
                                            break;
                                        case 1514185:
                                            if (!str3.equals("1714")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 64;
                                            }
                                            break;
                                        case 2133089:
                                            if (!str3.equals("F01H")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 65;
                                            }
                                            break;
                                        case 2133091:
                                            if (!str3.equals("F01J")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 66;
                                            }
                                            break;
                                        case 2133120:
                                            if (!str3.equals("F02H")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 67;
                                            }
                                            break;
                                        case 2133151:
                                            if (!str3.equals("F03H")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 68;
                                            }
                                            break;
                                        case 2133182:
                                            if (!str3.equals("F04H")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 69;
                                            }
                                            break;
                                        case 2133184:
                                            if (!str3.equals("F04J")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 70;
                                            }
                                            break;
                                        case 2436959:
                                            if (!str3.equals("P681")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 71;
                                            }
                                            break;
                                        case 2463773:
                                            if (!str3.equals("Q350")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 72;
                                            }
                                            break;
                                        case 2464648:
                                            if (!str3.equals("Q427")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 73;
                                            }
                                            break;
                                        case 2689555:
                                            if (!str3.equals("XE2X")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 74;
                                            }
                                            break;
                                        case 3154429:
                                            if (!str3.equals("fugu")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 75;
                                            }
                                            break;
                                        case 3284551:
                                            if (!str3.equals("kate")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 76;
                                            }
                                            break;
                                        case 3351335:
                                            if (!str3.equals("mido")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 77;
                                            }
                                            break;
                                        case 3386211:
                                            if (!str3.equals("p212")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 78;
                                            }
                                            break;
                                        case 41325051:
                                            if (!str3.equals("MEIZU_M5")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 79;
                                            }
                                            break;
                                        case 51349633:
                                            if (!str3.equals("601LV")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 80;
                                            }
                                            break;
                                        case 51350594:
                                            if (!str3.equals("602LV")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 81;
                                            }
                                            break;
                                        case 55178625:
                                            if (!str3.equals("Aura_Note_2")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 82;
                                            }
                                            break;
                                        case 61542055:
                                            if (!str3.equals("A1601")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 83;
                                            }
                                            break;
                                        case 65355429:
                                            if (!str3.equals("E5643")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 84;
                                            }
                                            break;
                                        case 66214468:
                                            if (!str3.equals("F3111")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 85;
                                            }
                                            break;
                                        case 66214470:
                                            if (!str3.equals("F3113")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 86;
                                            }
                                            break;
                                        case 66214473:
                                            if (!str3.equals("F3116")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 87;
                                            }
                                            break;
                                        case 66215429:
                                            if (!str3.equals("F3211")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 88;
                                            }
                                            break;
                                        case 66215431:
                                            if (!str3.equals("F3213")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 89;
                                            }
                                            break;
                                        case 66215433:
                                            if (!str3.equals("F3215")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 90;
                                            }
                                            break;
                                        case 66216390:
                                            if (!str3.equals("F3311")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 91;
                                            }
                                            break;
                                        case 76402249:
                                            if (!str3.equals("PRO7S")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 92;
                                            }
                                            break;
                                        case 76404105:
                                            if (!str3.equals("Q4260")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 93;
                                            }
                                            break;
                                        case 76404911:
                                            if (!str3.equals("Q4310")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 94;
                                            }
                                            break;
                                        case 80963634:
                                            if (!str3.equals("V23GB")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 95;
                                            }
                                            break;
                                        case 82882791:
                                            if (!str3.equals("X3_HK")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 96;
                                            }
                                            break;
                                        case 98715550:
                                            if (!str3.equals("i9031")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 97;
                                            }
                                            break;
                                        case 101370885:
                                            if (!str3.equals("l5460")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 98;
                                            }
                                            break;
                                        case 102844228:
                                            if (!str3.equals("le_x6")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 99;
                                            }
                                            break;
                                        case 165221241:
                                            if (!str3.equals("A2016a40")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 100;
                                            }
                                            break;
                                        case 182191441:
                                            if (!str3.equals("CPY83_I00")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 101;
                                            }
                                            break;
                                        case 245388979:
                                            if (!str3.equals("marino_f")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 102;
                                            }
                                            break;
                                        case 287431619:
                                            if (!str3.equals("griffin")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 103;
                                            }
                                            break;
                                        case 307593612:
                                            if (!str3.equals("A7010a48")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 104;
                                            }
                                            break;
                                        case 308517133:
                                            if (!str3.equals("A7020a48")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 105;
                                            }
                                            break;
                                        case 316215098:
                                            if (!str3.equals("TB3-730F")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 106;
                                            }
                                            break;
                                        case 316215116:
                                            if (!str3.equals("TB3-730X")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 107;
                                            }
                                            break;
                                        case 316246811:
                                            if (!str3.equals("TB3-850F")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 108;
                                            }
                                            break;
                                        case 316246818:
                                            if (!str3.equals("TB3-850M")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 109;
                                            }
                                            break;
                                        case 407160593:
                                            if (!str3.equals("Pixi5-10_4G")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 110;
                                            }
                                            break;
                                        case 507412548:
                                            if (!str3.equals("QM16XE_U")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 111;
                                            }
                                            break;
                                        case 793982701:
                                            if (!str3.equals("GIONEE_WBL5708")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 112;
                                            }
                                            break;
                                        case 794038622:
                                            if (!str3.equals("GIONEE_WBL7365")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 113;
                                            }
                                            break;
                                        case 794040393:
                                            if (!str3.equals("GIONEE_WBL7519")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 114;
                                            }
                                            break;
                                        case 835649806:
                                            if (!str3.equals("manning")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 115;
                                            }
                                            break;
                                        case 917340916:
                                            if (!str3.equals("A7000plus")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 116;
                                            }
                                            break;
                                        case 958008161:
                                            if (!str3.equals("j2xlteins")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 117;
                                            }
                                            break;
                                        case 1060579533:
                                            if (!str3.equals("panell_d")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 118;
                                            }
                                            break;
                                        case 1150207623:
                                            if (!str3.equals("LS-5017")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 119;
                                            }
                                            break;
                                        case 1176899427:
                                            if (!str3.equals("itel_S41")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 120;
                                            }
                                            break;
                                        case 1280332038:
                                            if (!str3.equals("hwALE-H")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 121;
                                            }
                                            break;
                                        case 1306947716:
                                            if (!str3.equals("EverStar_S")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 122;
                                            }
                                            break;
                                        case 1349174697:
                                            if (!str3.equals("htc_e56ml_dtul")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 123;
                                            }
                                            break;
                                        case 1522194893:
                                            if (!str3.equals("woods_f")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 124;
                                            }
                                            break;
                                        case 1691543273:
                                            if (!str3.equals("CPH1609")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 125;
                                            }
                                            break;
                                        case 1691544261:
                                            if (!str3.equals("CPH1715")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 126;
                                            }
                                            break;
                                        case 1709443163:
                                            if (!str3.equals("iball8735_9806")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 127;
                                            }
                                            break;
                                        case 1865889110:
                                            if (!str3.equals("santoni")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 128;
                                            }
                                            break;
                                        case 1906253259:
                                            if (!str3.equals("PB2-670M")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 129;
                                            }
                                            break;
                                        case 1977196784:
                                            if (!str3.equals("Infinix-X572")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 130;
                                            }
                                            break;
                                        case 2006372676:
                                            if (!str3.equals("BRAVIA_ATV3_4K")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 131;
                                            }
                                            break;
                                        case 2019281702:
                                            if (!str3.equals("DM-01K")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 132;
                                            }
                                            break;
                                        case 2029784656:
                                            if (!str3.equals("HWBLN-H")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 133;
                                            }
                                            break;
                                        case 2030379515:
                                            if (!str3.equals("HWCAM-H")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 134;
                                            }
                                            break;
                                        case 2033393791:
                                            if (!str3.equals("ASUS_X00AD_2")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 135;
                                            }
                                            break;
                                        case 2047190025:
                                            if (!str3.equals("ELUGA_Note")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 136;
                                            }
                                            break;
                                        case 2047252157:
                                            if (!str3.equals("ELUGA_Prim")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 137;
                                            }
                                            break;
                                        case 2048319463:
                                            if (!str3.equals("HWVNS-H")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 138;
                                            }
                                            break;
                                        case 2048855701:
                                            if (!str3.equals("HWWAS-H")) {
                                                b7 = -1;
                                            } else {
                                                b7 = 139;
                                            }
                                            break;
                                        default:
                                            b7 = -1;
                                            break;
                                    }
                                    switch (b7) {
                                        default:
                                            if (str2.equals("JSN-L21")) {
                                            }
                                        case 0:
                                        case 1:
                                        case 2:
                                        case 3:
                                        case 4:
                                        case j.STRING_FIELD_NUMBER /* 5 */:
                                        case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                        case j.DOUBLE_FIELD_NUMBER /* 7 */:
                                        case 8:
                                        case 9:
                                        case 10:
                                        case 11:
                                        case 12:
                                        case 13:
                                        case 14:
                                        case SentryLockReason.ANY /* 15 */:
                                        case 16:
                                        case 17:
                                        case 18:
                                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                                        case 20:
                                        case 21:
                                        case 22:
                                        case 23:
                                        case 24:
                                        case 25:
                                        case 26:
                                        case 27:
                                        case 28:
                                        case 29:
                                        case 30:
                                        case 31:
                                        case 32:
                                        case 33:
                                        case 34:
                                        case 35:
                                        case 36:
                                        case 37:
                                        case 38:
                                        case 39:
                                        case 40:
                                        case 41:
                                        case 42:
                                        case 43:
                                        case 44:
                                        case 45:
                                        case 46:
                                        case 47:
                                        case 48:
                                        case 49:
                                        case 50:
                                        case 51:
                                        case 52:
                                        case 53:
                                        case 54:
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case 60:
                                        case 61:
                                        case 62:
                                        case 63:
                                        case 64:
                                        case 65:
                                        case 66:
                                        case 67:
                                        case 68:
                                        case 69:
                                        case 70:
                                        case 71:
                                        case 72:
                                        case 73:
                                        case 74:
                                        case 75:
                                        case 76:
                                        case 77:
                                        case 78:
                                        case 79:
                                        case 80:
                                        case 81:
                                        case 82:
                                        case 83:
                                        case 84:
                                        case 85:
                                        case 86:
                                        case 87:
                                        case 88:
                                        case 89:
                                        case 90:
                                        case 91:
                                        case 92:
                                        case 93:
                                        case 94:
                                        case 95:
                                        case 96:
                                        case 97:
                                        case 98:
                                        case 99:
                                        case LoggerBatchProcessor.MAX_BATCH_SIZE /* 100 */:
                                        case 101:
                                        case 102:
                                        case 103:
                                        case 104:
                                        case 105:
                                        case 106:
                                        case 107:
                                        case 108:
                                        case 109:
                                        case 110:
                                        case 111:
                                        case 112:
                                        case 113:
                                        case 114:
                                        case 115:
                                        case 116:
                                        case 117:
                                        case 118:
                                        case 119:
                                        case 120:
                                        case 121:
                                        case 122:
                                        case 123:
                                        case 124:
                                        case 125:
                                        case 126:
                                        case 127:
                                        case 128:
                                        case 129:
                                        case 130:
                                        case 131:
                                        case 132:
                                        case 133:
                                        case 134:
                                        case 135:
                                        case 136:
                                        case 137:
                                        case 138:
                                        case 139:
                                            z4 = true;
                                            break;
                                    }
                                }
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case j.STRING_FIELD_NUMBER /* 5 */:
                            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                            case 8:
                                z4 = true;
                                break;
                        }
                    }
                    f9128L1 = z4;
                    f9127K1 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f9128L1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x003f  */
    public static int E0(n nVar, C0091p c0091p) {
        int i4 = c0091p.u;
        int i5 = c0091p.f2272v;
        if (i4 != -1 && i5 != -1) {
            String str = c0091p.n;
            str.getClass();
            if ("video/dolby-vision".equals(str)) {
                Pair pairC = AbstractC0129d.c(c0091p);
                if (pairC == null) {
                    str = "video/hevc";
                } else {
                    int iIntValue = ((Integer) pairC.first).intValue();
                    if (iIntValue == 512 || iIntValue == 1 || iIntValue == 2) {
                        str = "video/avc";
                    } else if (iIntValue == 1024) {
                        str = "video/av01";
                    } else {
                        str = "video/hevc";
                    }
                }
            }
            switch (str) {
                case "video/3gpp":
                case "video/av01":
                case "video/mp4v-es":
                case "video/x-vnd.on2.vp8":
                    return ((i4 * i5) * 3) / 4;
                case "video/hevc":
                    return Math.max(2097152, ((i4 * i5) * 3) / 4);
                case "video/avc":
                    String str2 = Build.MODEL;
                    if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(Build.MANUFACTURER) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !nVar.f7167f)))) {
                        return ((G.g(i5, 16) * G.g(i4, 16)) * 768) / 4;
                    }
                    break;
                case "video/x-vnd.on2.vp9":
                    return ((i4 * i5) * 3) / 8;
            }
        }
        return -1;
    }

    public static List F0(Context context, i iVar, C0091p c0091p, boolean z4, boolean z5) {
        String str = c0091p.n;
        if (str == null) {
            return a0.f8942o;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !p093w.j.i(context)) {
            String strC = w.c(c0091p);
            List listA = strC == null ? a0.f8942o : iVar.a(strC, z4, z5);
            if (!listA.isEmpty()) {
                return listA;
            }
        }
        return w.g(iVar, c0091p, z4, z5);
    }

    public static int G0(n nVar, C0091p c0091p) {
        int i4 = c0091p.f2266o;
        List list = c0091p.f2268q;
        if (i4 == -1) {
            return E0(nVar, c0091p);
        }
        int size = list.size();
        int length = 0;
        for (int i5 = 0; i5 < size; i5++) {
            length += ((byte[]) list.get(i5)).length;
        }
        return c0091p.f2266o + length;
    }

    @Override // p043k0.r, p006b0.AbstractC0166a
    public final void C(float f3, float f5) throws C0175j {
        super.C(f3, f5);
        E e5 = this.f9148e1;
        if (e5 != null) {
            e5.w(f3);
        } else {
            this.f9140W0.h(f3);
        }
        u uVar = this.f9143Z0;
        if (uVar != null) {
            uVar.c(f3);
        }
    }

    @Override // p006b0.AbstractC0166a
    public final boolean F(long j4) {
        if (this.f7182A0 == -9223372036854775807L || j4 < this.f9161t1) {
            return false;
        }
        long j5 = this.f7197I0;
        return j5 == -9223372036854775807L || j4 > j5;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:50:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x009b  */
    /* JADX WARN: Code duplicated, block: B:55:0x009f  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:62:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final Surface H0(n nVar) {
        boolean z4;
        l lVar;
        int i4;
        RuntimeException runtimeException;
        Error error;
        E e5 = this.f9148e1;
        if (e5 != null) {
            return e5.d();
        }
        Surface surface = this.i1;
        if (surface != null) {
            return surface;
        }
        if (Build.VERSION.SDK_INT >= 35 && nVar.f7168h) {
            return null;
        }
        a.u(P0(nVar));
        m mVar = this.j1;
        if (mVar != null && mVar.f9172k != nVar.f7167f && mVar != null) {
            mVar.release();
            this.j1 = null;
        }
        if (this.j1 == null) {
            Context context = this.f9136R0;
            boolean z5 = nVar.f7167f;
            boolean z6 = false;
            if (z5) {
                if (!m.b(context)) {
                    z4 = false;
                }
                a.u(z4);
                lVar = new l("ExoPlayer:PlaceholderSurface");
                if (z5) {
                    i4 = m.n;
                } else {
                    i4 = 0;
                }
                lVar.start();
                Handler handler = new Handler(lVar.getLooper(), lVar);
                lVar.f9168l = handler;
                lVar.f9167k = new RunnableC0133h(handler);
                synchronized (lVar) {
                    lVar.f9168l.obtainMessage(1, i4, 0).sendToTarget();
                    while (lVar.f9170o == null && lVar.n == null && lVar.f9169m == null) {
                        try {
                            lVar.wait();
                        } catch (InterruptedException unused) {
                            z6 = true;
                        }
                    }
                }
                if (z6) {
                    Thread.currentThread().interrupt();
                }
                runtimeException = lVar.n;
                if (runtimeException == null) {
                    throw runtimeException;
                }
                error = lVar.f9169m;
                if (error == null) {
                    throw error;
                }
                m mVar2 = lVar.f9170o;
                mVar2.getClass();
                this.j1 = mVar2;
            } else {
                int i5 = m.n;
            }
            z4 = true;
            a.u(z4);
            lVar = new l("ExoPlayer:PlaceholderSurface");
            if (z5) {
                i4 = m.n;
            } else {
                i4 = 0;
            }
            lVar.start();
            Handler handler2 = new Handler(lVar.getLooper(), lVar);
            lVar.f9168l = handler2;
            lVar.f9167k = new RunnableC0133h(handler2);
            synchronized (lVar) {
                lVar.f9168l.obtainMessage(1, i4, 0).sendToTarget();
                while (lVar.f9170o == null) {
                    lVar.wait();
                }
                if (z6) {
                    Thread.currentThread().interrupt();
                }
                runtimeException = lVar.n;
                if (runtimeException == null) {
                    throw runtimeException;
                }
                error = lVar.f9169m;
                if (error == null) {
                    throw error;
                }
                m mVar3 = lVar.f9170o;
                mVar3.getClass();
                this.j1 = mVar3;
            }
        }
        return this.j1;
    }

    @Override // p043k0.r
    public final C0169d I(n nVar, C0091p c0091p, C0091p c0091p2) {
        int i4;
        C0169d c0169dB = nVar.b(c0091p, c0091p2);
        int i5 = c0169dB.f4175e;
        c cVar = this.f9145b1;
        cVar.getClass();
        if (c0091p2.u > cVar.f110a || c0091p2.f2272v > cVar.f111b) {
            i5 |= 256;
        }
        if (G0(nVar, c0091p2) > cVar.f112c) {
            i5 |= 64;
        }
        if (this.f9155n1 != Integer.MIN_VALUE) {
            float f3 = c0091p.y;
            if (f3 != -1.0f) {
                float f5 = c0091p2.y;
                if (f5 != -1.0f && Math.abs(f5 - f3) > 1.0f && ((i4 = Build.VERSION.SDK_INT) < 30 || (i4 == 30 && Build.MODEL.startsWith("MiTV")))) {
                    i5 |= 65536;
                }
            }
        }
        int i6 = i5;
        return new C0169d(nVar.f7163a, c0091p, c0091p2, i6 != 0 ? 0 : c0169dB.d, i6);
    }

    public final boolean I0(n nVar) {
        if (this.f9148e1 != null) {
            return true;
        }
        Surface surface = this.i1;
        if (surface == null || !surface.isValid()) {
            return (Build.VERSION.SDK_INT >= 35 && nVar.f7168h) || P0(nVar);
        }
        return true;
    }

    @Override // p043k0.r
    public final m J(IllegalStateException illegalStateException, n nVar) {
        Surface surface = this.i1;
        f fVar = new f(illegalStateException, nVar);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return fVar;
    }

    public final boolean J0(f fVar) {
        if (l() || fVar.d(536870912)) {
            return true;
        }
        long j4 = this.f9134G1;
        return j4 == -9223372036854775807L || j4 - (fVar.f3328q - this.f7195H0.f7179c) <= 100000;
    }

    public final void K0() {
        if (this.f9157p1 > 0) {
            this.f4144q.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j4 = jElapsedRealtime - this.f9156o1;
            int i4 = this.f9157p1;
            o oVar = this.f9138T0;
            Handler handler = oVar.f4865a;
            if (handler != null) {
                handler.post(new A(oVar, i4, j4));
            }
            this.f9157p1 = 0;
            this.f9156o1 = jElapsedRealtime;
        }
    }

    public final void L0() {
        p043k0.k kVar;
        if (this.f9130B1 && (kVar = this.f7218X) != null) {
            this.f9132D1 = new j(this, kVar);
            if (Build.VERSION.SDK_INT >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                kVar.d(bundle);
            }
        }
    }

    public final void M0(p043k0.k kVar, int i4, long j4) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        kVar.i(j4, i4);
        Trace.endSection();
        this.f7193G0.f4161e++;
        this.f9158q1 = 0;
        if (this.f9148e1 == null) {
            e0 e0Var = this.y1;
            boolean zEquals = e0Var.equals(e0.d);
            o oVar = this.f9138T0;
            if (!zEquals && !e0Var.equals(this.f9166z1)) {
                this.f9166z1 = e0Var;
                oVar.b(e0Var);
            }
            t tVar = this.f9140W0;
            boolean z4 = tVar.f9199e != 3;
            tVar.f9199e = 3;
            tVar.f9205l.getClass();
            tVar.g = G.M(SystemClock.elapsedRealtime());
            if (!z4 || (surface = this.i1) == null) {
                return;
            }
            Handler handler = oVar.f4865a;
            if (handler != null) {
                handler.post(new io.sentry.android.core.m(oVar, surface, SystemClock.elapsedRealtime(), 2));
            }
            this.f9153l1 = true;
        }
    }

    public final void N0(Object obj) throws C0175j {
        Handler handler;
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        Surface surface2 = this.i1;
        o oVar = this.f9138T0;
        if (surface2 == surface) {
            if (surface != null) {
                e0 e0Var = this.f9166z1;
                if (e0Var != null) {
                    oVar.b(e0Var);
                }
                Surface surface3 = this.i1;
                if (surface3 == null || !this.f9153l1 || (handler = oVar.f4865a) == null) {
                    return;
                }
                handler.post(new io.sentry.android.core.m(oVar, surface3, SystemClock.elapsedRealtime(), 2));
                return;
            }
            return;
        }
        this.i1 = surface;
        E e5 = this.f9148e1;
        t tVar = this.f9140W0;
        if (e5 == null) {
            tVar.g(surface);
        }
        this.f9153l1 = false;
        int i4 = this.f4145r;
        p043k0.k kVar = this.f7218X;
        if (kVar != null && this.f9148e1 == null) {
            n nVar = this.f7225e0;
            nVar.getClass();
            if (!I0(nVar) || this.f9146c1) {
                n0();
                X();
            } else {
                Surface surfaceH0 = H0(nVar);
                if (surfaceH0 != null) {
                    kVar.G(surfaceH0);
                } else {
                    if (Build.VERSION.SDK_INT < 35) {
                        throw new IllegalStateException();
                    }
                    kVar.E();
                }
            }
        }
        if (surface != null) {
            e0 e0Var2 = this.f9166z1;
            if (e0Var2 != null) {
                oVar.b(e0Var2);
            }
        } else {
            this.f9166z1 = null;
            E e6 = this.f9148e1;
            if (e6 != null) {
                e6.c();
            }
        }
        if (i4 == 2) {
            E e7 = this.f9148e1;
            if (e7 != null) {
                e7.j(true);
            } else {
                tVar.c(true);
            }
        }
        L0();
    }

    @Override // p043k0.r
    public final int O(f fVar) {
        if (Build.VERSION.SDK_INT >= 34) {
            return ((this.f9160s1 == null && !this.f9130B1) || fVar.f3328q >= this.f4148v || J0(fVar)) ? 0 : 32;
        }
        return 0;
    }

    public final boolean O0(long j4, long j5, boolean z4, boolean z5) throws C0175j {
        if (this.f9148e1 != null && this.f9137S0) {
            j5 -= -this.f9133F1;
        }
        if (j4 < -500000 && !z4) {
            c0 c0Var = this.f4146s;
            c0Var.getClass();
            int iO = c0Var.o(j5 - this.u);
            if (iO != 0) {
                this.f9161t1 = j5;
                PriorityQueue priorityQueue = this.f9144a1;
                if (z5) {
                    C0168c c0168c = this.f7193G0;
                    int i4 = c0168c.d + iO;
                    c0168c.d = i4;
                    c0168c.f4162f += this.f9159r1;
                    c0168c.d = priorityQueue.size() + i4;
                } else {
                    this.f7193G0.f4165j++;
                    R0(priorityQueue.size() + iO, this.f9159r1);
                }
                if (this.f7218X != null) {
                    if (x0()) {
                        n0();
                        X();
                    } else if (v0()) {
                        M();
                    } else {
                        this.f7202L0 = true;
                    }
                }
                E e5 = this.f9148e1;
                if (e5 != null) {
                    e5.e(false);
                }
                return true;
            }
        }
        return false;
    }

    @Override // p043k0.r
    public final float P(float f3, C0091p c0091p, C0091p[] c0091pArr) {
        n nVar;
        float fMax = -1.0f;
        for (C0091p c0091p2 : c0091pArr) {
            float f5 = c0091p2.y;
            if (f5 != -1.0f) {
                fMax = Math.max(fMax, f5);
            }
        }
        float f6 = fMax == -1.0f ? -1.0f : fMax * f3;
        if (this.f9160s1 == null || (nVar = this.f7225e0) == null) {
            return f6;
        }
        int i4 = c0091p.u;
        int i5 = c0091p.f2272v;
        float f7 = -3.4028235E38f;
        if (nVar.f7169i) {
            float f8 = nVar.f7172l;
            if (f8 != -3.4028235E38f && nVar.f7170j == i4 && nVar.f7171k == i5) {
                f7 = f8;
            } else {
                float f9 = 1024.0f;
                if (!nVar.g(i4, i5, 1024.0f)) {
                    f7 = 0.0f;
                    while (true) {
                        float f10 = f9 - f7;
                        if (Math.abs(f10) <= 5.0f) {
                            break;
                        }
                        float f11 = (f10 / 2.0f) + f7;
                        if (nVar.g(i4, i5, f11)) {
                            f7 = f11;
                        } else {
                            f9 = f11;
                        }
                    }
                } else {
                    f7 = 1024.0f;
                }
                nVar.f7172l = f7;
                nVar.f7170j = i4;
                nVar.f7171k = i5;
            }
        }
        return f6 != -1.0f ? Math.max(f6, f7) : f7;
    }

    public final boolean P0(n nVar) {
        if (this.f9130B1 || D0(nVar.f7163a)) {
            return false;
        }
        return !nVar.f7167f || m.b(this.f9136R0);
    }

    @Override // p043k0.r
    public final ArrayList Q(i iVar, C0091p c0091p, boolean z4) {
        boolean z5 = this.f9130B1;
        Context context = this.f9136R0;
        List listF0 = F0(context, iVar, c0091p, z4, z5);
        HashMap map = w.f7251a;
        ArrayList arrayList = new ArrayList(listF0);
        Collections.sort(arrayList, new s(new p011c0.b(context, c0091p)));
        return arrayList;
    }

    public final void Q0(p043k0.k kVar, int i4) {
        Trace.beginSection("skipVideoBuffer");
        kVar.l(i4);
        Trace.endSection();
        this.f7193G0.f4162f++;
    }

    public final void R0(int i4, int i5) {
        C0168c c0168c = this.f7193G0;
        c0168c.f4163h += i4;
        int i6 = i4 + i5;
        c0168c.g += i6;
        this.f9157p1 += i6;
        int i7 = this.f9158q1 + i6;
        this.f9158q1 = i7;
        c0168c.f4164i = Math.max(i7, c0168c.f4164i);
        int i8 = this.f9139U0;
        if (i8 <= 0 || this.f9157p1 < i8) {
            return;
        }
        K0();
    }

    public final void S0(B b5) {
        T t4 = this.f4150z;
        if (t4.p()) {
            this.f9134G1 = -9223372036854775807L;
            return;
        }
        int iB = t4.b(b5.f8058a);
        if (iB == -1) {
            this.f9134G1 = -9223372036854775807L;
        } else {
            this.f9134G1 = t4.f(iB, new Q(), false).d;
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x013c  */
    /* JADX WARN: Instruction removed from duplicated block: B:69:0x013c, please report this as an issue */
    @Override // p043k0.r
    public final e T(n nVar, C0091p c0091p, MediaCrypto mediaCrypto, float f3) {
        C0082g c0082g;
        int i4;
        c cVar;
        Point point;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        byte b5;
        boolean z4;
        Pair pairC;
        int iE0;
        String str = nVar.f7165c;
        C0091p[] c0091pArr = this.f4147t;
        c0091pArr.getClass();
        int i5 = c0091p.u;
        float f5 = c0091p.y;
        C0082g c0082g2 = c0091p.f2243D;
        int i6 = c0091p.f2272v;
        int iG0 = G0(nVar, c0091p);
        if (c0091pArr.length == 1) {
            if (iG0 != -1 && (iE0 = E0(nVar, c0091p)) != -1) {
                iG0 = Math.min((int) (iG0 * 1.5f), iE0);
            }
            cVar = new c(i5, i6, iG0);
            c0082g = c0082g2;
            i4 = i6;
        } else {
            int length = c0091pArr.length;
            int iMax = i5;
            int iMax2 = i6;
            int i7 = 0;
            boolean z5 = false;
            while (i7 < length) {
                C0091p c0091p2 = c0091pArr[i7];
                C0091p[] c0091pArr2 = c0091pArr;
                if (c0082g2 != null && c0091p2.f2243D == null) {
                    C0090o c0090oA = c0091p2.a();
                    c0090oA.f2209C = c0082g2;
                    c0091p2 = new C0091p(c0090oA);
                }
                C0169d c0169dB = nVar.b(c0091p, c0091p2);
                int i8 = length;
                int i9 = c0091p2.f2272v;
                if (c0169dB.d != 0) {
                    int i10 = c0091p2.u;
                    b5 = -1;
                    z5 |= i10 == -1 || i9 == -1;
                    iMax = Math.max(iMax, i10);
                    iMax2 = Math.max(iMax2, i9);
                    iG0 = Math.max(iG0, G0(nVar, c0091p2));
                } else {
                    b5 = -1;
                }
                length = i8;
                i7++;
                c0091pArr = c0091pArr2;
            }
            if (z5) {
                AbstractC0126a.s("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
                boolean z6 = i6 > i5;
                int i11 = z6 ? i6 : i5;
                boolean z7 = z6;
                int i12 = z6 ? i5 : i6;
                float f6 = i12 / i11;
                int i13 = 0;
                while (true) {
                    c0082g = c0082g2;
                    if (i13 < 9) {
                        int i14 = f9126J1[i13];
                        int i15 = i13;
                        int i16 = (int) (i14 * f6);
                        if (i14 > i11 && i16 > i12) {
                            if (!z7) {
                                i16 = i14;
                            }
                            if (!z7) {
                                i14 = i16;
                            }
                            int i17 = i12;
                            MediaCodecInfo.CodecCapabilities codecCapabilities = nVar.d;
                            if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
                                point = null;
                            } else {
                                int widthAlignment = videoCapabilities.getWidthAlignment();
                                int heightAlignment = videoCapabilities.getHeightAlignment();
                                point = new Point(G.g(i16, widthAlignment) * widthAlignment, G.g(i14, heightAlignment) * heightAlignment);
                            }
                            if (point != null) {
                                i4 = i6;
                                if (nVar.g(point.x, point.y, f5)) {
                                }
                            } else {
                                i4 = i6;
                            }
                            i13 = i15 + 1;
                            i6 = i4;
                            c0082g2 = c0082g;
                            i12 = i17;
                            i11 = i11;
                        }
                        if (point != null) {
                            iMax = Math.max(iMax, point.x);
                            iMax2 = Math.max(iMax2, point.y);
                            C0090o c0090oA2 = c0091p.a();
                            c0090oA2.f2236t = iMax;
                            c0090oA2.u = iMax2;
                            iG0 = Math.max(iG0, E0(nVar, new C0091p(c0090oA2)));
                            AbstractC0126a.s("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
                        }
                    }
                    i4 = i6;
                    point = null;
                    if (point != null) {
                        iMax = Math.max(iMax, point.x);
                        iMax2 = Math.max(iMax2, point.y);
                        C0090o c0090oA3 = c0091p.a();
                        c0090oA3.f2236t = iMax;
                        c0090oA3.u = iMax2;
                        iG0 = Math.max(iG0, E0(nVar, new C0091p(c0090oA3)));
                        AbstractC0126a.s("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
                    }
                }
            } else {
                c0082g = c0082g2;
                i4 = i6;
            }
            cVar = new c(iMax, iMax2, iG0);
        }
        this.f9145b1 = cVar;
        int i18 = this.f9130B1 ? this.f9131C1 : 0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", i5);
        mediaFormat.setInteger("height", i4);
        AbstractC0126a.r(mediaFormat, c0091p.f2268q);
        if (f5 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f5);
        }
        AbstractC0126a.n(mediaFormat, "rotation-degrees", c0091p.f2274z);
        if (c0082g != null) {
            C0082g c0082g3 = c0082g;
            AbstractC0126a.n(mediaFormat, "color-transfer", c0082g3.f2190c);
            AbstractC0126a.n(mediaFormat, "color-standard", c0082g3.f2188a);
            AbstractC0126a.n(mediaFormat, "color-range", c0082g3.f2189b);
            byte[] bArr = c0082g3.d;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(c0091p.n) && (pairC = AbstractC0129d.c(c0091p)) != null) {
            AbstractC0126a.n(mediaFormat, "profile", ((Integer) pairC.first).intValue());
        }
        mediaFormat.setInteger("max-width", cVar.f110a);
        mediaFormat.setInteger("max-height", cVar.f111b);
        AbstractC0126a.n(mediaFormat, "max-input-size", cVar.f112c);
        mediaFormat.setInteger("priority", 0);
        if (f3 != -1.0f) {
            mediaFormat.setFloat("operating-rate", f3);
        }
        if (this.V0) {
            z4 = true;
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            z4 = true;
        }
        if (i18 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", z4);
            mediaFormat.setInteger("audio-session-id", i18);
        }
        if (Build.VERSION.SDK_INT >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f9129A1));
        }
        G(mediaFormat);
        Surface surfaceH0 = H0(nVar);
        if (this.f9148e1 != null && !G.I(this.f9136R0)) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        return new e(nVar, mediaFormat, c0091p, surfaceH0, mediaCrypto, null);
    }

    public final void T0(long j4) {
        C0168c c0168c = this.f7193G0;
        c0168c.f4166k += j4;
        c0168c.f4167l++;
        this.f9163v1 += j4;
        this.f9164w1++;
    }

    @Override // p043k0.r
    public final void U(f fVar) {
        if (this.f9147d1) {
            ByteBuffer byteBuffer = fVar.f3329r;
            byteBuffer.getClass();
            if (byteBuffer.remaining() >= 7) {
                byte b5 = byteBuffer.get();
                short s4 = byteBuffer.getShort();
                short s5 = byteBuffer.getShort();
                byte b6 = byteBuffer.get();
                byte b7 = byteBuffer.get();
                byteBuffer.position(0);
                if (b5 == -75 && s4 == 60 && s5 == 1 && b6 == 4) {
                    if (b7 == 0 || b7 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        p043k0.k kVar = this.f7218X;
                        kVar.getClass();
                        Bundle bundle = new Bundle();
                        bundle.putByteArray("hdr10-plus-info", bArr);
                        kVar.d(bundle);
                    }
                }
            }
        }
    }

    @Override // p043k0.r
    public final boolean Z(C0091p c0091p) throws C0175j {
        E e5 = this.f9148e1;
        if (e5 == null || e5.a()) {
            return true;
        }
        try {
            return this.f9148e1.m(c0091p);
        } catch (D e6) {
            throw g(e6, c0091p, false, 7000);
        }
    }

    @Override // p043k0.r
    public final void a0(Exception exc) {
        AbstractC0126a.f("MediaCodecVideoRenderer", "Video codec error", exc);
        o oVar = this.f9138T0;
        Handler handler = oVar.f4865a;
        if (handler != null) {
            handler.post(new A(oVar, exc, 1));
        }
    }

    @Override // p043k0.r, p006b0.AbstractC0166a, p006b0.h0
    public final void b(int i4, Object obj) throws C0175j {
        if (i4 == 1) {
            N0(obj);
            return;
        }
        if (i4 == 7) {
            obj.getClass();
            s sVar = (s) obj;
            this.E1 = sVar;
            E e5 = this.f9148e1;
            if (e5 != null) {
                e5.i(sVar);
                return;
            }
            return;
        }
        if (i4 == 10) {
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            if (this.f9131C1 != iIntValue) {
                this.f9131C1 = iIntValue;
                if (this.f9130B1) {
                    n0();
                    return;
                }
                return;
            }
            return;
        }
        if (i4 == 4) {
            obj.getClass();
            int iIntValue2 = ((Integer) obj).intValue();
            this.f9154m1 = iIntValue2;
            p043k0.k kVar = this.f7218X;
            if (kVar != null) {
                kVar.u(iIntValue2);
                return;
            }
            return;
        }
        if (i4 == 5) {
            obj.getClass();
            int iIntValue3 = ((Integer) obj).intValue();
            this.f9155n1 = iIntValue3;
            E e6 = this.f9148e1;
            if (e6 != null) {
                e6.v(iIntValue3);
                return;
            }
            y yVar = this.f9140W0.f9197b;
            if (yVar.f9221j == iIntValue3) {
                return;
            }
            yVar.f9221j = iIntValue3;
            yVar.d(true);
            return;
        }
        if (i4 == 13) {
            obj.getClass();
            List list = (List) obj;
            if (list.equals(d0.f2179a)) {
                E e7 = this.f9148e1;
                if (e7 == null || !e7.a()) {
                    return;
                }
                this.f9148e1.p();
                return;
            }
            this.f9151h1 = list;
            E e8 = this.f9148e1;
            if (e8 != null) {
                e8.f(list);
                return;
            }
            return;
        }
        if (i4 == 14) {
            obj.getClass();
            t tVar = (t) obj;
            if (tVar.f2802a == 0 || tVar.f2803b == 0) {
                return;
            }
            this.f9152k1 = tVar;
            E e9 = this.f9148e1;
            if (e9 != null) {
                Surface surface = this.i1;
                surface.getClass();
                e9.l(surface, tVar);
                return;
            }
            return;
        }
        switch (i4) {
            case 16:
                obj.getClass();
                this.f9129A1 = ((Integer) obj).intValue();
                p043k0.k kVar2 = this.f7218X;
                if (kVar2 != null && Build.VERSION.SDK_INT >= 35) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("importance", Math.max(0, -this.f9129A1));
                    kVar2.d(bundle);
                }
                break;
            case 17:
                Surface surface2 = this.i1;
                N0(null);
                obj.getClass();
                ((k) obj).b(1, surface2);
                break;
            case 18:
                boolean z4 = this.f9160s1 != null;
                n0 n0Var = (n0) obj;
                this.f9160s1 = n0Var;
                if (z4 != (n0Var != null)) {
                    A0(this.f7219Y);
                }
                break;
            default:
                super.b(i4, obj);
                break;
        }
    }

    @Override // p043k0.r
    public final void b0(long j4, long j5, String str) {
        String str2;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        o oVar = this.f9138T0;
        Handler handler = oVar.f4865a;
        if (handler != null) {
            str2 = str;
            handler.post(new A(oVar, str2, j4, j5));
        } else {
            str2 = str;
        }
        this.f9146c1 = D0(str2);
        n nVar = this.f7225e0;
        nVar.getClass();
        boolean z4 = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(nVar.f7164b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = nVar.d;
            if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
                if (codecProfileLevel.profile == 16384) {
                    z4 = true;
                    break;
                }
            }
        }
        this.f9147d1 = z4;
        L0();
    }

    @Override // p043k0.r
    public final void c0(C0167b c0167b) {
        o oVar = this.f9138T0;
        Handler handler = oVar.f4865a;
        if (handler != null) {
            handler.post(new io.sentry.android.ndk.a(24, oVar, c0167b));
        }
    }

    @Override // p043k0.r
    public final void d0(String str) {
        o oVar = this.f9138T0;
        Handler handler = oVar.f4865a;
        if (handler != null) {
            handler.post(new A(oVar, str, 2));
        }
    }

    @Override // p043k0.r
    public final C0169d e0(d dVar) throws C0175j {
        C0169d c0169dE0 = super.e0(dVar);
        C0091p c0091p = (C0091p) dVar.f2006m;
        c0091p.getClass();
        o oVar = this.f9138T0;
        Handler handler = oVar.f4865a;
        if (handler != null) {
            handler.post(new io.sentry.android.ndk.a(oVar, c0091p, c0169dE0, 26));
        }
        u uVar = this.f9143Z0;
        if (uVar != null) {
            uVar.b();
        }
        return c0169dE0;
    }

    @Override // p043k0.r
    public final void f0(C0091p c0091p, MediaFormat mediaFormat) {
        int integer;
        int i4;
        p043k0.k kVar = this.f7218X;
        if (kVar != null) {
            kVar.u(this.f9154m1);
        }
        if (this.f9130B1) {
            i4 = c0091p.u;
            integer = c0091p.f2272v;
        } else {
            mediaFormat.getClass();
            boolean z4 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            int integer2 = z4 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            integer = z4 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
            i4 = integer2;
        }
        float f3 = c0091p.f2240A;
        int i5 = c0091p.f2274z;
        if (i5 == 90 || i5 == 270) {
            f3 = 1.0f / f3;
            int i6 = integer;
            integer = i4;
            i4 = i6;
        }
        this.y1 = new e0(f3, i4, integer);
        E e5 = this.f9148e1;
        if (e5 == null || !this.H1) {
            this.f9140W0.f(c0091p.y);
        } else {
            C0090o c0090oA = c0091p.a();
            c0090oA.f2236t = i4;
            c0090oA.u = integer;
            c0090oA.f2239z = f3;
            C0091p c0091p2 = new C0091p(c0090oA);
            int i7 = this.f9150g1;
            List list = this.f9151h1;
            if (list == null) {
                p091v2.G g = I.f8912l;
                list = a0.f8942o;
            }
            e5.s(c0091p2, this.f7195H0.f7178b, i7, list);
            this.f9150g1 = 2;
        }
        this.H1 = false;
    }

    @Override // p006b0.AbstractC0166a
    public final void h() {
        E e5 = this.f9148e1;
        if (e5 == null) {
            t tVar = this.f9140W0;
            if (tVar.f9199e == 0) {
                tVar.f9199e = 1;
                return;
            }
            return;
        }
        int i4 = this.f9150g1;
        if (i4 == 0 || i4 == 1) {
            this.f9150g1 = 0;
        } else {
            e5.u();
        }
    }

    @Override // p043k0.r
    public final void h0(long j4) {
        super.h0(j4);
        if (this.f9130B1) {
            return;
        }
        this.f9159r1--;
    }

    @Override // p043k0.r
    public final void i0() {
        E e5 = this.f9148e1;
        if (e5 != null) {
            e5.t();
            if (this.f9133F1 == -9223372036854775807L) {
                this.f9133F1 = this.f7195H0.f7178b;
            }
            this.f9148e1.r(-this.f9133F1);
        } else {
            this.f9140W0.e(2);
        }
        this.H1 = true;
        L0();
    }

    @Override // p043k0.r
    public final void j0(f fVar) {
        this.f9135I1 = 0;
        int iO = O(fVar);
        if ((Build.VERSION.SDK_INT < 34 || (iO & 32) == 0) && !this.f9130B1) {
            this.f9159r1++;
        }
    }

    @Override // p006b0.AbstractC0166a
    public final String k() {
        return "MediaCodecVideoRenderer";
    }

    @Override // p043k0.r
    public final boolean l0(long j4, long j5, p043k0.k kVar, ByteBuffer byteBuffer, int i4, int i5, int i6, long j6, boolean z4, boolean z5, C0091p c0091p) {
        int i7;
        kVar.getClass();
        long j7 = j6 - this.f7195H0.f7179c;
        int i8 = 0;
        while (true) {
            PriorityQueue priorityQueue = this.f9144a1;
            Long l3 = (Long) priorityQueue.peek();
            if (l3 == null || l3.longValue() >= j6) {
                break;
            }
            i8++;
            priorityQueue.poll();
        }
        R0(i8, 0);
        E e5 = this.f9148e1;
        if (e5 != null) {
            if (!z4 || z5) {
                return e5.q(j6, new h(this, kVar, i4, j7));
            }
            Q0(kVar, i4);
            return true;
        }
        int iA = this.f9140W0.a(j6, j4, j5, this.f7195H0.f7178b, z4, z5, this.f9141X0);
        b bVar = this.f9141X0;
        u uVar = this.f9143Z0;
        if (uVar != null && iA != 5 && iA != 4) {
            uVar.a(j6, bVar.f1838a);
        }
        if (iA == 0) {
            this.f4144q.getClass();
            long jNanoTime = System.nanoTime();
            s sVar = this.E1;
            if (sVar != null) {
                sVar.a(j7, jNanoTime, c0091p, this.f7220Z);
            }
            M0(kVar, i4, jNanoTime);
            T0(bVar.f1838a);
            return true;
        }
        if (iA == 1) {
            long j8 = bVar.f1839b;
            long j9 = bVar.f1838a;
            if (j8 == this.f9165x1) {
                Q0(kVar, i4);
            } else {
                s sVar2 = this.E1;
                if (sVar2 != null) {
                    i7 = i4;
                    sVar2.a(j7, j8, c0091p, this.f7220Z);
                } else {
                    i7 = i4;
                }
                M0(kVar, i7, j8);
            }
            T0(j9);
            this.f9165x1 = j8;
            return true;
        }
        if (iA == 2) {
            Trace.beginSection("dropVideoBuffer");
            kVar.l(i4);
            Trace.endSection();
            R0(0, 1);
            T0(bVar.f1838a);
            return true;
        }
        if (iA == 3) {
            Q0(kVar, i4);
            T0(bVar.f1838a);
            return true;
        }
        if (iA == 4 || iA == 5) {
            return false;
        }
        throw new IllegalStateException(String.valueOf(iA));
    }

    @Override // p006b0.AbstractC0166a
    public final boolean m() {
        if (!this.f7185C0) {
            return false;
        }
        E e5 = this.f9148e1;
        return e5 == null || e5.b();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    @Override // p006b0.AbstractC0166a
    public final boolean o() {
        boolean zK;
        boolean z4 = false;
        if (this.f7207O != null) {
            if (l()) {
                zK = this.x;
            } else {
                c0 c0Var = this.f4146s;
                c0Var.getClass();
                zK = c0Var.k();
            }
            if (zK) {
                z4 = true;
            } else {
                if (this.f7234n0 >= 0) {
                    z4 = true;
                } else if (this.f7232l0 != -9223372036854775807L) {
                    this.f4144q.getClass();
                    if (SystemClock.elapsedRealtime() < this.f7232l0) {
                        z4 = true;
                    }
                }
            }
        }
        E e5 = this.f9148e1;
        if (e5 != null) {
            return e5.k(z4);
        }
        if (z4 && (this.f7218X == null || this.f9130B1)) {
            return true;
        }
        return this.f9140W0.b(z4);
    }

    @Override // p043k0.r
    public final void o0() {
        E e5 = this.f9148e1;
        if (e5 != null) {
            e5.t();
        }
    }

    @Override // p043k0.r, p006b0.AbstractC0166a
    public final void p() {
        C0168c c0168c;
        o oVar = this.f9138T0;
        this.f9166z1 = null;
        this.f9134G1 = -9223372036854775807L;
        L0();
        this.f9153l1 = false;
        this.f9132D1 = null;
        this.f9162u1 = true;
        try {
            super.p();
            c0168c = this.f7193G0;
            oVar.getClass();
            synchronized (c0168c) {
            }
        } finally {
            c0168c = this.f7193G0;
            oVar.getClass();
            synchronized (c0168c) {
                Handler handler = oVar.f4865a;
                if (handler != null) {
                    handler.post(new io.sentry.android.ndk.a(27, oVar, c0168c));
                }
                oVar.b(e0.d);
            }
        }
    }

    @Override // p006b0.AbstractC0166a
    public final void q(boolean z4, boolean z5) {
        E e5;
        this.f7193G0 = new C0168c();
        l0 l0Var = this.n;
        l0Var.getClass();
        boolean z6 = l0Var.f4264b;
        a.u((z6 && this.f9131C1 == 0) ? false : true);
        if (this.f9130B1 != z6) {
            this.f9130B1 = z6;
            n0();
        }
        C0168c c0168c = this.f7193G0;
        o oVar = this.f9138T0;
        Handler handler = oVar.f4865a;
        if (handler != null) {
            handler.post(new A(oVar, c0168c, 5));
        }
        boolean z7 = this.f9149f1;
        t tVar = this.f9140W0;
        if (!z7) {
            if (this.f9151h1 != null && this.f9148e1 == null) {
                p009b3.c cVar = new p009b3.c();
                cVar.d = this.f9136R0.getApplicationContext();
                cVar.f4362e = tVar;
                cVar.f4361c = 15000L;
                u uVar = new u();
                Range range = new Range(Double.valueOf(0.0d), Double.valueOf(1.0d / ((double) 1.0f)));
                uVar.d = range;
                uVar.f9209c = ((Double) range.getUpper()).doubleValue();
                uVar.f9207a = -9223372036854775807L;
                uVar.f9208b = -9223372036854775807L;
                cVar.f4364h = uVar;
                cVar.g = X.B.f2723a;
                cVar.f4359a = true;
                long j4 = this.f9142Y0;
                cVar.f4361c = j4 != -9223372036854775807L ? -j4 : -9223372036854775807L;
                X.B b5 = this.f4144q;
                b5.getClass();
                cVar.g = b5;
                a.u(!cVar.f4360b);
                if (((p) cVar.f4363f) == null) {
                    cVar.f4363f = new p();
                }
                r rVar = new r(cVar);
                cVar.f4360b = true;
                if (1 >= rVar.f9195q) {
                    rVar.f9195q = 1;
                }
                SparseArray sparseArray = rVar.f9184c;
                if (G.l(sparseArray, 0)) {
                    e5 = (E) sparseArray.get(0);
                } else {
                    n nVar = new n(rVar, rVar.f9182a);
                    rVar.g.add(nVar);
                    sparseArray.put(0, nVar);
                    e5 = nVar;
                }
                this.f9148e1 = e5;
            }
            this.f9149f1 = true;
        }
        E e6 = this.f9148e1;
        if (e6 == null) {
            X.B b6 = this.f4144q;
            b6.getClass();
            tVar.f9205l = b6;
            tVar.e(!z5 ? 1 : 0);
            return;
        }
        e6.o(new g(this));
        s sVar = this.E1;
        if (sVar != null) {
            this.f9148e1.i(sVar);
        }
        if (this.i1 != null && !this.f9152k1.equals(t.f2801c)) {
            this.f9148e1.l(this.i1, this.f9152k1);
        }
        this.f9148e1.v(this.f9155n1);
        this.f9148e1.w(this.f7216V);
        List list = this.f9151h1;
        if (list != null) {
            this.f9148e1.f(list);
        }
        this.f9150g1 = !z5 ? 1 : 0;
        this.f7201K0 = true;
    }

    @Override // p043k0.r
    public final void q0() {
        super.q0();
        this.f9144a1.clear();
        this.f9159r1 = 0;
        this.f9135I1 = 0;
        this.f9162u1 = false;
    }

    @Override // p043k0.r, p006b0.AbstractC0166a
    public final void r(long j4, boolean z4, boolean z5) throws C0175j {
        E e5 = this.f9148e1;
        if (e5 != null && !z4) {
            e5.e(true);
        }
        if (z5) {
            this.f9161t1 = j4;
        }
        super.r(j4, z4, z5);
        E e6 = this.f9148e1;
        t tVar = this.f9140W0;
        if (e6 == null) {
            tVar.f9197b.b();
            tVar.f9201h = -9223372036854775807L;
            tVar.f9200f = -9223372036854775807L;
            tVar.f9199e = Math.min(tVar.f9199e, 1);
            tVar.f9202i = -9223372036854775807L;
        }
        u uVar = this.f9143Z0;
        if (uVar != null) {
            uVar.b();
        }
        if (z4) {
            E e7 = this.f9148e1;
            if (e7 != null) {
                e7.j(false);
            } else {
                tVar.c(false);
            }
        }
        L0();
        this.f9158q1 = 0;
    }

    @Override // p006b0.AbstractC0166a
    public final void s() {
        E e5 = this.f9148e1;
        if (e5 == null || !this.f9137S0) {
            return;
        }
        e5.release();
    }

    @Override // p006b0.AbstractC0166a
    public final void t() {
        try {
            try {
                this.f7237q0 = false;
                p0();
                n0();
                p004a3.b bVar = this.f7212R;
                if (bVar != null) {
                    bVar.w(null);
                }
                this.f7212R = null;
                this.f9149f1 = false;
                this.f9133F1 = -9223372036854775807L;
                m mVar = this.j1;
                if (mVar != null) {
                    mVar.release();
                    this.j1 = null;
                }
            } catch (Throwable th) {
                p004a3.b bVar2 = this.f7212R;
                if (bVar2 != null) {
                    bVar2.w(null);
                }
                this.f7212R = null;
                throw th;
            }
        } catch (Throwable th2) {
            this.f9149f1 = false;
            this.f9133F1 = -9223372036854775807L;
            m mVar2 = this.j1;
            if (mVar2 != null) {
                mVar2.release();
                this.j1 = null;
            }
            throw th2;
        }
    }

    @Override // p006b0.AbstractC0166a
    public final void u() {
        this.f9157p1 = 0;
        this.f4144q.getClass();
        this.f9156o1 = SystemClock.elapsedRealtime();
        this.f9163v1 = 0L;
        this.f9164w1 = 0;
        E e5 = this.f9148e1;
        if (e5 != null) {
            e5.n();
        } else {
            this.f9140W0.d();
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003b  */
    @Override // p043k0.r
    public final boolean u0(f fVar) {
        boolean z4;
        long j4;
        boolean z5 = false;
        if (!J0(fVar)) {
            long j5 = fVar.f3328q;
            boolean z6 = j5 < this.f4148v;
            u uVar = this.f9143Z0;
            if (uVar != null) {
                long j6 = uVar.f9207a;
                if (j6 == -9223372036854775807L) {
                    j4 = -9223372036854775807L;
                } else {
                    j4 = (long) (((j5 - j6) * uVar.f9209c) + uVar.f9208b);
                }
                if (j4 == -9223372036854775807L || j4 >= this.f9142Y0) {
                    z4 = false;
                } else {
                    z4 = true;
                }
            } else {
                z4 = false;
            }
            if ((z6 || z4) && !fVar.d(268435456)) {
                if (fVar.d(67108864)) {
                    fVar.e();
                    z5 = true;
                }
                if (z5) {
                    if (z6) {
                        this.f7193G0.d++;
                    } else {
                        this.f9144a1.add(Long.valueOf(fVar.f3328q));
                        this.f9135I1++;
                    }
                }
                return z5;
            }
        }
        return false;
    }

    @Override // p006b0.AbstractC0166a
    public final void v() {
        K0();
        int i4 = this.f9164w1;
        if (i4 != 0) {
            long j4 = this.f9163v1;
            o oVar = this.f9138T0;
            Handler handler = oVar.f4865a;
            if (handler != null) {
                handler.post(new A(oVar, j4, i4));
            }
            this.f9163v1 = 0L;
            this.f9164w1 = 0;
        }
        E e5 = this.f9148e1;
        if (e5 != null) {
            e5.g();
        } else {
            t tVar = this.f9140W0;
            tVar.d = false;
            tVar.f9202i = -9223372036854775807L;
            y yVar = tVar.f9197b;
            yVar.d = false;
            v vVar = yVar.f9216c;
            if (vVar != null) {
                vVar.b();
            }
            yVar.a();
        }
        u uVar = this.f9143Z0;
        if (uVar != null) {
            uVar.b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0027  */
    @Override // p043k0.r
    public final boolean v0() {
        boolean z4;
        C0091p c0091p = this.f7219Y;
        long j4 = this.f9134G1;
        if (j4 != -9223372036854775807L) {
            if (this.f7204M0 + 1 + j4 > Long.MAX_VALUE - (this.f7195H0.f7179c + j4)) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z4 = true;
        }
        return this.f9160s1 == null || this.f9162u1 || this.f9130B1 || (c0091p != null && c0091p.f2267p > 0) || z4 || this.f7195H0.f7180e != -9223372036854775807L;
    }

    @Override // p043k0.r, p006b0.AbstractC0166a
    public final void w(C0091p[] c0091pArr, long j4, long j5, B b5) {
        super.w(c0091pArr, j4, j5, b5);
        S0(b5);
        u uVar = this.f9143Z0;
        if (uVar != null) {
            uVar.b();
        }
    }

    @Override // p043k0.r
    public final boolean w0(n nVar) {
        return I0(nVar);
    }

    @Override // p006b0.AbstractC0166a
    public final void x() {
        B b5 = this.f4137A;
        if (b5 != null) {
            S0(b5);
        }
    }

    @Override // p043k0.r
    public final boolean x0() {
        n nVar = this.f7225e0;
        if (this.f9148e1 != null && nVar != null) {
            String str = nVar.f7163a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder")) {
                return true;
            }
        }
        return super.x0();
    }

    @Override // p043k0.r, p006b0.AbstractC0166a
    public final void z(long j4, long j5) throws C0175j {
        E e5 = this.f9148e1;
        if (e5 != null) {
            try {
                e5.h(j4, j5);
            } catch (D e6) {
                throw g(e6, e6.f9094k, false, 7001);
            }
        }
        super.z(j4, j5);
    }

    @Override // p043k0.r
    public final int z0(i iVar, C0091p c0091p) {
        boolean z4;
        int i4 = 0;
        if (!U.G.m(c0091p.n)) {
            return AbstractC0166a.f(0, 0, 0, 0);
        }
        boolean z5 = c0091p.f2269r != null;
        Context context = this.f9136R0;
        List listF0 = F0(context, iVar, c0091p, z5, false);
        if (z5 && listF0.isEmpty()) {
            listF0 = F0(context, iVar, c0091p, false, false);
        }
        if (listF0.isEmpty()) {
            return AbstractC0166a.f(1, 0, 0, 0);
        }
        int i5 = c0091p.f2253O;
        if (i5 != 0 && i5 != 2) {
            return AbstractC0166a.f(2, 0, 0, 0);
        }
        n nVar = (n) listF0.get(0);
        boolean zE = nVar.e(context, c0091p);
        if (!zE) {
            int i6 = 1;
            while (true) {
                if (i6 >= listF0.size()) {
                    z4 = true;
                    break;
                }
                n nVar2 = (n) listF0.get(i6);
                if (nVar2.e(context, c0091p)) {
                    z4 = false;
                    zE = true;
                    nVar = nVar2;
                    break;
                }
                i6++;
            }
        } else {
            z4 = true;
            break;
        }
        int i7 = zE ? 4 : 3;
        int i8 = nVar.f(c0091p) ? 16 : 8;
        int i9 = nVar.g ? 64 : 0;
        int i10 = z4 ? 128 : 0;
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(c0091p.n) && !p093w.j.i(context)) {
            i10 = 256;
        }
        if (zE) {
            List listF1 = F0(context, iVar, c0091p, z5, true);
            if (!listF1.isEmpty()) {
                HashMap map = w.f7251a;
                ArrayList arrayList = new ArrayList(listF1);
                Collections.sort(arrayList, new s(new p011c0.b(context, c0091p)));
                n nVar3 = (n) arrayList.get(0);
                if (nVar3.e(context, c0091p) && nVar3.f(c0091p)) {
                    i4 = 32;
                }
            }
        }
        return i7 | i8 | i4 | i9 | i10;
    }
}
