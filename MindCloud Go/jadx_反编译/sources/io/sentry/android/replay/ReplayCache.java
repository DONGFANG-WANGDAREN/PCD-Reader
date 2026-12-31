package io.sentry.android.replay;

import G3.l;
import G3.n;
import K3.f;
import K3.i;
import K3.r;
import K3.u;
import Q3.d;
import T3.o;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.compose.runtime.internal.StabilityInferred;
import io.sentry.DateUtils;
import io.sentry.ISentryLifecycleToken;
import io.sentry.ReplayRecording;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.android.replay.video.MuxerConfig;
import io.sentry.android.replay.video.SimpleVideoEncoder;
import io.sentry.protocol.SentryId;
import io.sentry.rrweb.RRWebEvent;
import io.sentry.rrweb.RRWebOptionsEvent;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.util.FileUtils;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import p093w.k;
import p100x3.g;
import p100x3.m;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class ReplayCache implements Closeable {
    public static final String ONGOING_SEGMENT = ".ongoing_segment";
    public static final String SEGMENT_KEY_BIT_RATE = "config.bit-rate";
    public static final String SEGMENT_KEY_FRAME_RATE = "config.frame-rate";
    public static final String SEGMENT_KEY_HEIGHT = "config.height";
    public static final String SEGMENT_KEY_ID = "segment.id";
    public static final String SEGMENT_KEY_REPLAY_ID = "replay.id";
    public static final String SEGMENT_KEY_REPLAY_RECORDING = "replay.recording";
    public static final String SEGMENT_KEY_REPLAY_SCREEN_AT_START = "replay.screen-at-start";
    public static final String SEGMENT_KEY_REPLAY_TYPE = "replay.type";
    public static final String SEGMENT_KEY_TIMESTAMP = "segment.timestamp";
    public static final String SEGMENT_KEY_WIDTH = "config.width";
    private SimpleVideoEncoder encoder;
    private final AutoClosableReentrantLock encoderLock;
    private final List<ReplayFrame> frames;
    private final AutoClosableReentrantLock framesLock;
    private final AtomicBoolean isClosed;
    private final AutoClosableReentrantLock lock;
    private final LinkedHashMap<String, String> ongoingSegment;
    private final p097w3.a ongoingSegmentFile$delegate;
    private final SentryOptions options;
    private final p097w3.a replayCacheDir$delegate;
    private final SentryId replayId;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean fromDisk$lambda$3(ReplayCache replayCache, File file, String str) throws Exception {
            i.b(str);
            if (str.endsWith(".jpg")) {
                File file2 = new File(file, str);
                String name = file2.getName();
                i.d(name, "getName(...)");
                int iV = (6 & 2) != 0 ? o.V(name) : 0;
                i.e(name, "<this>");
                i.e(".", "string");
                int iLastIndexOf = name.lastIndexOf(".", iV);
                if (iLastIndexOf != -1) {
                    name = name.substring(0, iLastIndexOf);
                    i.d(name, "substring(...)");
                }
                Long lM0 = o.m0(name);
                if (lM0 != null) {
                    ReplayCache.addFrame$default(replayCache, file2, lM0.longValue(), null, 4, null);
                }
            }
            return false;
        }

        public static /* synthetic */ LastSegmentData fromDisk$sentry_android_replay_release$default(Companion companion, SentryOptions sentryOptions, SentryId sentryId, Function1 function1, int i4, Object obj) {
            if ((i4 & 4) != 0) {
                function1 = null;
            }
            return companion.fromDisk$sentry_android_replay_release(sentryOptions, sentryId, function1);
        }

        /* JADX WARN: Code duplicated, block: B:92:0x01ff  */
        public final LastSegmentData fromDisk$sentry_android_replay_release(SentryOptions sentryOptions, SentryId sentryId, Function1 function1) throws IOException {
            Date dateTime;
            SentryReplayEvent.ReplayType replayTypeValueOf;
            LastSegmentData lastSegmentData;
            final ReplayCache replayCache;
            Iterable linkedList;
            String str = "";
            i.e(sentryOptions, RRWebOptionsEvent.EVENT_TAG);
            i.e(sentryId, "replayId");
            File fileMakeReplayCacheDir = makeReplayCacheDir(sentryOptions, sentryId);
            File file = new File(fileMakeReplayCacheDir, ReplayCache.ONGOING_SEGMENT);
            if (!file.exists()) {
                sentryOptions.getLogger().log(SentryLevel.DEBUG, "No ongoing segment found for replay: %s", sentryId);
                FileUtils.deleteRecursively(fileMakeReplayCacheDir);
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), T3.a.f2007a), 8192);
            try {
                Iterator it = new S3.a(new n(0, bufferedReader)).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    List listH0 = o.h0((String) it.next(), new String[]{"="}, 2);
                    linkedHashMap.put((String) listH0.get(0), (String) listH0.get(1));
                }
                bufferedReader.close();
                String str2 = (String) linkedHashMap.get(ReplayCache.SEGMENT_KEY_HEIGHT);
                Integer numL0 = str2 != null ? o.l0(str2) : null;
                String str3 = (String) linkedHashMap.get(ReplayCache.SEGMENT_KEY_WIDTH);
                Integer numL1 = str3 != null ? o.l0(str3) : null;
                String str4 = (String) linkedHashMap.get(ReplayCache.SEGMENT_KEY_FRAME_RATE);
                Integer numL2 = str4 != null ? o.l0(str4) : null;
                String str5 = (String) linkedHashMap.get(ReplayCache.SEGMENT_KEY_BIT_RATE);
                Integer numL3 = str5 != null ? o.l0(str5) : null;
                String str6 = (String) linkedHashMap.get(ReplayCache.SEGMENT_KEY_ID);
                Integer numL4 = str6 != null ? o.l0(str6) : null;
                try {
                    String str7 = (String) linkedHashMap.get(ReplayCache.SEGMENT_KEY_TIMESTAMP);
                    if (str7 == null) {
                        str7 = "";
                    }
                    dateTime = DateUtils.getDateTime(str7);
                } catch (Throwable unused) {
                    dateTime = null;
                }
                try {
                    String str8 = (String) linkedHashMap.get(ReplayCache.SEGMENT_KEY_REPLAY_TYPE);
                    if (str8 != null) {
                        str = str8;
                    }
                    replayTypeValueOf = SentryReplayEvent.ReplayType.valueOf(str);
                } catch (Throwable unused2) {
                    replayTypeValueOf = null;
                }
                if (numL0 == null || numL1 == null || numL2 == null || numL3 == null || numL4 == null) {
                    lastSegmentData = null;
                } else {
                    lastSegmentData = null;
                    if (numL4.intValue() != -1 && dateTime != null && replayTypeValueOf != null) {
                        ScreenshotRecorderConfig screenshotRecorderConfig = new ScreenshotRecorderConfig(numL1.intValue(), numL0.intValue(), 1.0f, 1.0f, numL2.intValue(), numL3.intValue());
                        if (function1 == null || (replayCache = (ReplayCache) function1.invoke(sentryId)) == null) {
                            replayCache = new ReplayCache(sentryOptions, sentryId);
                        }
                        File replayCacheDir$sentry_android_replay_release = replayCache.getReplayCacheDir$sentry_android_replay_release();
                        if (replayCacheDir$sentry_android_replay_release != null) {
                            replayCacheDir$sentry_android_replay_release.listFiles(new FilenameFilter() { // from class: io.sentry.android.replay.a
                                @Override // java.io.FilenameFilter
                                public final boolean accept(File file2, String str9) {
                                    return ReplayCache.Companion.fromDisk$lambda$3(replayCache, file2, str9);
                                }
                            });
                        }
                        if (replayCache.getFrames$sentry_android_replay_release().isEmpty()) {
                            sentryOptions.getLogger().log(SentryLevel.DEBUG, "No frames found for replay: %s, deleting the replay", sentryId);
                            FileUtils.deleteRecursively(fileMakeReplayCacheDir);
                            return null;
                        }
                        List<ReplayFrame> frames$sentry_android_replay_release = replayCache.getFrames$sentry_android_replay_release();
                        if (frames$sentry_android_replay_release.size() > 1) {
                            Comparator comparator = new Comparator() { // from class: io.sentry.android.replay.ReplayCache$Companion$fromDisk$$inlined$sortBy$1
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.util.Comparator
                                public final int compare(T t4, T t5) {
                                    Long lValueOf = Long.valueOf(((ReplayFrame) t4).getTimestamp());
                                    Long lValueOf2 = Long.valueOf(((ReplayFrame) t5).getTimestamp());
                                    if (lValueOf == lValueOf2) {
                                        return 0;
                                    }
                                    return lValueOf.compareTo(lValueOf2);
                                }
                            };
                            if (frames$sentry_android_replay_release.size() > 1) {
                                Collections.sort(frames$sentry_android_replay_release, comparator);
                            }
                        }
                        SentryReplayEvent.ReplayType replayType = SentryReplayEvent.ReplayType.SESSION;
                        int iIntValue = replayTypeValueOf == replayType ? numL4.intValue() : 0;
                        if (replayTypeValueOf != replayType) {
                            dateTime = DateUtils.getDateTime(((ReplayFrame) g.r(replayCache.getFrames$sentry_android_replay_release())).getTimestamp());
                            i.b(dateTime);
                        }
                        Date date = dateTime;
                        long timestamp = (((ReplayFrame) g.x(replayCache.getFrames$sentry_android_replay_release())).getTimestamp() - date.getTime()) + ((long) (1000 / numL2.intValue()));
                        String str9 = (String) linkedHashMap.get(ReplayCache.SEGMENT_KEY_REPLAY_RECORDING);
                        if (str9 != null) {
                            ReplayRecording replayRecording = (ReplayRecording) sentryOptions.getSerializer().deserialize(new StringReader(str9), ReplayRecording.class);
                            if ((replayRecording != null ? replayRecording.getPayload() : null) != null) {
                                List<? extends RRWebEvent> payload = replayRecording.getPayload();
                                i.b(payload);
                                linkedList = new LinkedList(payload);
                            } else {
                                linkedList = null;
                            }
                            if (linkedList == null) {
                                linkedList = p100x3.o.f9257k;
                            }
                        } else {
                            linkedList = p100x3.o.f9257k;
                        }
                        return new LastSegmentData(screenshotRecorderConfig, replayCache, date, iIntValue, timestamp, replayTypeValueOf, (String) linkedHashMap.get(ReplayCache.SEGMENT_KEY_REPLAY_SCREEN_AT_START), g.z(linkedList, new Comparator() { // from class: io.sentry.android.replay.ReplayCache$Companion$fromDisk$$inlined$sortedBy$1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t4, T t5) {
                                Long lValueOf = Long.valueOf(((RRWebEvent) t4).getTimestamp());
                                Long lValueOf2 = Long.valueOf(((RRWebEvent) t5).getTimestamp());
                                if (lValueOf == lValueOf2) {
                                    return 0;
                                }
                                return lValueOf.compareTo(lValueOf2);
                            }
                        }));
                    }
                }
                sentryOptions.getLogger().log(SentryLevel.DEBUG, "Incorrect segment values found for replay: %s, deleting the replay", sentryId);
                FileUtils.deleteRecursively(fileMakeReplayCacheDir);
                return lastSegmentData;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    k2.a.i(bufferedReader, th);
                    throw th2;
                }
            }
        }

        public final File makeReplayCacheDir(SentryOptions sentryOptions, SentryId sentryId) {
            i.e(sentryOptions, RRWebOptionsEvent.EVENT_TAG);
            i.e(sentryId, "replayId");
            String cacheDirPath = sentryOptions.getCacheDirPath();
            if (cacheDirPath == null || cacheDirPath.length() == 0) {
                sentryOptions.getLogger().log(SentryLevel.WARNING, "SentryOptions.cacheDirPath is not set, session replay is no-op", new Object[0]);
                return null;
            }
            String cacheDirPath2 = sentryOptions.getCacheDirPath();
            i.b(cacheDirPath2);
            File file = new File(cacheDirPath2, "replay_" + sentryId);
            file.mkdirs();
            return file;
        }

        private Companion() {
        }
    }

    public ReplayCache(SentryOptions sentryOptions, SentryId sentryId) {
        i.e(sentryOptions, RRWebOptionsEvent.EVENT_TAG);
        i.e(sentryId, "replayId");
        this.options = sentryOptions;
        this.replayId = sentryId;
        this.isClosed = new AtomicBoolean(false);
        this.encoderLock = new AutoClosableReentrantLock();
        this.lock = new AutoClosableReentrantLock();
        this.framesLock = new AutoClosableReentrantLock();
        this.replayCacheDir$delegate = k.h(new ReplayCache$replayCacheDir$2(this));
        this.frames = new ArrayList();
        this.ongoingSegment = new LinkedHashMap<>();
        this.ongoingSegmentFile$delegate = k.h(new ReplayCache$ongoingSegmentFile$2(this));
    }

    public static /* synthetic */ void addFrame$default(ReplayCache replayCache, File file, long j4, String str, int i4, Object obj) throws Exception {
        if ((i4 & 4) != 0) {
            str = null;
        }
        replayCache.addFrame(file, j4, str);
    }

    public static /* synthetic */ void addFrame$sentry_android_replay_release$default(ReplayCache replayCache, Bitmap bitmap, long j4, String str, int i4, Object obj) throws IOException {
        if ((i4 & 4) != 0) {
            str = null;
        }
        replayCache.addFrame$sentry_android_replay_release(bitmap, j4, str);
    }

    public static /* synthetic */ GeneratedVideo createVideoOf$default(ReplayCache replayCache, long j4, long j5, int i4, int i5, int i6, int i7, int i8, File file, int i9, Object obj) {
        int i10;
        File file2;
        if ((i9 & 128) != 0) {
            File replayCacheDir$sentry_android_replay_release = replayCache.getReplayCacheDir$sentry_android_replay_release();
            StringBuilder sb = new StringBuilder();
            i10 = i4;
            sb.append(i10);
            sb.append(".mp4");
            file2 = new File(replayCacheDir$sentry_android_replay_release, sb.toString());
        } else {
            i10 = i4;
            file2 = file;
        }
        return replayCache.createVideoOf(j4, j5, i10, i5, i6, i7, i8, file2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deleteFile(File file) {
        try {
            if (file.delete()) {
                return;
            }
            this.options.getLogger().log(SentryLevel.ERROR, "Failed to delete replay frame: %s", file.getAbsolutePath());
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.ERROR, th, "Failed to delete replay frame: %s", file.getAbsolutePath());
        }
    }

    private final boolean encode(ReplayFrame replayFrame) {
        if (replayFrame == null) {
            return false;
        }
        try {
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(replayFrame.getScreenshot().getAbsolutePath());
            ISentryLifecycleToken iSentryLifecycleTokenAcquire = this.encoderLock.acquire();
            try {
                SimpleVideoEncoder simpleVideoEncoder = this.encoder;
                if (simpleVideoEncoder != null) {
                    i.b(bitmapDecodeFile);
                    simpleVideoEncoder.encode(bitmapDecodeFile);
                }
                p000a.a.v(iSentryLifecycleTokenAcquire, null);
                bitmapDecodeFile.recycle();
                return true;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    p000a.a.v(iSentryLifecycleTokenAcquire, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            this.options.getLogger().log(SentryLevel.WARNING, "Unable to decode bitmap and encode it into a video, skipping frame", th3);
            return false;
        }
    }

    public final void addFrame(File file, long j4, String str) throws Exception {
        i.e(file, "screenshot");
        ReplayFrame replayFrame = new ReplayFrame(file, j4, str);
        ISentryLifecycleToken iSentryLifecycleTokenAcquire = this.framesLock.acquire();
        try {
            this.frames.add(replayFrame);
            p000a.a.v(iSentryLifecycleTokenAcquire, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                p000a.a.v(iSentryLifecycleTokenAcquire, th);
                throw th2;
            }
        }
    }

    public final void addFrame$sentry_android_replay_release(Bitmap bitmap, long j4, String str) throws IOException {
        i.e(bitmap, "bitmap");
        if (getReplayCacheDir$sentry_android_replay_release() == null || bitmap.isRecycled()) {
            return;
        }
        File replayCacheDir$sentry_android_replay_release = getReplayCacheDir$sentry_android_replay_release();
        if (replayCacheDir$sentry_android_replay_release != null) {
            replayCacheDir$sentry_android_replay_release.mkdirs();
        }
        File file = new File(getReplayCacheDir$sentry_android_replay_release(), j4 + ".jpg");
        file.createNewFile();
        synchronized (bitmap) {
            if (bitmap.isRecycled()) {
                return;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, this.options.getSessionReplay().getQuality().screenshotQuality, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                addFrame(file, j4, str);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    k2.a.i(fileOutputStream, th);
                    throw th2;
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Exception {
        ISentryLifecycleToken iSentryLifecycleTokenAcquire = this.encoderLock.acquire();
        try {
            SimpleVideoEncoder simpleVideoEncoder = this.encoder;
            if (simpleVideoEncoder != null) {
                simpleVideoEncoder.release();
            }
            this.encoder = null;
            p000a.a.v(iSentryLifecycleTokenAcquire, null);
            this.isClosed.set(true);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                p000a.a.v(iSentryLifecycleTokenAcquire, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:135:0x016c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0166 A[LOOP:0: B:44:0x00ee->B:79:0x0166, LOOP_END] */
    public final GeneratedVideo createVideoOf(long j4, long j5, int i4, int i5, int i6, int i7, int i8, File file) throws Exception {
        ISentryLifecycleToken iSentryLifecycleToken;
        int i9;
        i.e(file, "videoFile");
        if (file.exists() && file.length() > 0) {
            file.delete();
        }
        ISentryLifecycleToken iSentryLifecycleTokenAcquire = this.framesLock.acquire();
        try {
            ArrayList<ReplayFrame> arrayList = this.frames.isEmpty() ? new ArrayList() : g.C(this.frames);
            Throwable th = null;
            p000a.a.v(iSentryLifecycleTokenAcquire, null);
            if (arrayList.isEmpty()) {
                this.options.getLogger().log(SentryLevel.DEBUG, "No captured frames, skipping generating a video segment", new Object[0]);
                return null;
            }
            ISentryLifecycleToken iSentryLifecycleTokenAcquire2 = this.encoderLock.acquire();
            try {
                iSentryLifecycleToken = iSentryLifecycleTokenAcquire2;
                try {
                    SimpleVideoEncoder simpleVideoEncoder = new SimpleVideoEncoder(this.options, new MuxerConfig(file, i6, i5, i7, i8, null, 32, null), null, 4, null);
                    simpleVideoEncoder.start();
                    p000a.a.v(iSentryLifecycleToken, null);
                    this.encoder = simpleVideoEncoder;
                    long j6 = ((long) 1000) / ((long) i7);
                    Object objT = g.t(arrayList);
                    long j7 = j5 + j4;
                    Q3.f fVar = j7 <= Long.MIN_VALUE ? Q3.f.n : new Q3.f(j5, j7 - 1);
                    i.e(fVar, "<this>");
                    boolean z4 = j6 > 0;
                    Long lValueOf = Long.valueOf(j6);
                    if (!z4) {
                        throw new IllegalArgumentException("Step must be positive, was: " + lValueOf + '.');
                    }
                    long j8 = fVar.f1416k;
                    long j9 = fVar.f1417l;
                    long j10 = fVar.f1418m > 0 ? j6 : -j6;
                    long j11 = new d(j8, j9, j10).f1417l;
                    if ((j10 > 0 && j8 <= j11) || (j10 < 0 && j11 <= j8)) {
                        Object obj = objT;
                        long j12 = j8;
                        int i10 = 0;
                        while (true) {
                            for (ReplayFrame replayFrame : arrayList) {
                                long j13 = j12 + j6;
                                long timestamp = replayFrame.getTimestamp();
                                if (j12 <= timestamp && timestamp <= j13) {
                                    obj = replayFrame;
                                    break;
                                }
                                if (replayFrame.getTimestamp() > j13) {
                                    break;
                                }
                            }
                            Throwable th2 = th;
                            if (!encode((ReplayFrame) obj)) {
                                if (obj != null) {
                                    deleteFile(((ReplayFrame) obj).getScreenshot());
                                    ISentryLifecycleToken iSentryLifecycleTokenAcquire3 = this.framesLock.acquire();
                                    try {
                                        List<ReplayFrame> list = this.frames;
                                        if ((list instanceof L3.a) && !(list instanceof L3.b)) {
                                            u.e(list, "kotlin.collections.MutableCollection");
                                            throw th2;
                                        }
                                        list.remove(obj);
                                        p000a.a.v(iSentryLifecycleTokenAcquire3, th2);
                                        arrayList.remove(obj);
                                        obj = null;
                                    } catch (Throwable th3) {
                                        try {
                                            throw th3;
                                        } catch (Throwable th4) {
                                            p000a.a.v(iSentryLifecycleTokenAcquire3, th3);
                                            throw th4;
                                        }
                                    }
                                }
                                if (j12 != j11) {
                                    i9 = i10;
                                    break;
                                }
                                j12 += j10;
                                j10 = j10;
                                th = null;
                            } else {
                                i10++;
                            }
                            if (j12 != j11) {
                                i9 = i10;
                                break;
                            }
                            j12 += j10;
                            j10 = j10;
                            th = null;
                        }
                    } else {
                        i9 = 0;
                    }
                    if (i9 == 0) {
                        this.options.getLogger().log(SentryLevel.DEBUG, "Generated a video with no frames, not capturing a replay segment", new Object[0]);
                        deleteFile(file);
                        return null;
                    }
                    ISentryLifecycleToken iSentryLifecycleTokenAcquire4 = this.encoderLock.acquire();
                    try {
                        SimpleVideoEncoder simpleVideoEncoder2 = this.encoder;
                        if (simpleVideoEncoder2 != null) {
                            simpleVideoEncoder2.release();
                        }
                        SimpleVideoEncoder simpleVideoEncoder3 = this.encoder;
                        long duration = simpleVideoEncoder3 != null ? simpleVideoEncoder3.getDuration() : 0L;
                        this.encoder = null;
                        p000a.a.v(iSentryLifecycleTokenAcquire4, null);
                        rotate$sentry_android_replay_release(j7);
                        return new GeneratedVideo(file, i9, duration);
                    } catch (Throwable th5) {
                        try {
                            throw th5;
                        } catch (Throwable th6) {
                            p000a.a.v(iSentryLifecycleTokenAcquire4, th5);
                            throw th6;
                        }
                    }
                } catch (Throwable th7) {
                    th = th7;
                    Throwable th8 = th;
                    try {
                        throw th8;
                    } catch (Throwable th9) {
                        p000a.a.v(iSentryLifecycleToken, th8);
                        throw th9;
                    }
                }
            } catch (Throwable th10) {
                th = th10;
                iSentryLifecycleToken = iSentryLifecycleTokenAcquire2;
            }
        } catch (Throwable th11) {
            try {
                throw th11;
            } catch (Throwable th12) {
                p000a.a.v(iSentryLifecycleTokenAcquire, th11);
                throw th12;
            }
        }
    }

    public final Long firstFrameTimestamp$sentry_android_replay_release() throws Exception {
        ISentryLifecycleToken iSentryLifecycleTokenAcquire = this.framesLock.acquire();
        try {
            ReplayFrame replayFrame = (ReplayFrame) g.t(this.frames);
            Long lValueOf = replayFrame != null ? Long.valueOf(replayFrame.getTimestamp()) : null;
            p000a.a.v(iSentryLifecycleTokenAcquire, null);
            return lValueOf;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                p000a.a.v(iSentryLifecycleTokenAcquire, th);
                throw th2;
            }
        }
    }

    public final List<ReplayFrame> getFrames$sentry_android_replay_release() {
        return this.frames;
    }

    public final File getOngoingSegmentFile$sentry_android_replay_release() {
        return (File) this.ongoingSegmentFile$delegate.getValue();
    }

    public final File getReplayCacheDir$sentry_android_replay_release() {
        return (File) this.replayCacheDir$delegate.getValue();
    }

    public final void persistSegmentValues$sentry_android_replay_release(String str, String str2) throws Exception {
        File ongoingSegmentFile$sentry_android_replay_release;
        File ongoingSegmentFile$sentry_android_replay_release2;
        i.e(str, "key");
        ISentryLifecycleToken iSentryLifecycleTokenAcquire = this.lock.acquire();
        try {
            if (this.isClosed.get()) {
                p000a.a.v(iSentryLifecycleTokenAcquire, null);
                return;
            }
            File ongoingSegmentFile$sentry_android_replay_release3 = getOngoingSegmentFile$sentry_android_replay_release();
            if ((ongoingSegmentFile$sentry_android_replay_release3 == null || !ongoingSegmentFile$sentry_android_replay_release3.exists()) && (ongoingSegmentFile$sentry_android_replay_release = getOngoingSegmentFile$sentry_android_replay_release()) != null) {
                ongoingSegmentFile$sentry_android_replay_release.createNewFile();
            }
            if (this.ongoingSegment.isEmpty() && (ongoingSegmentFile$sentry_android_replay_release2 = getOngoingSegmentFile$sentry_android_replay_release()) != null) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(ongoingSegmentFile$sentry_android_replay_release2), T3.a.f2007a), 8192);
                try {
                    S3.a aVar = new S3.a(new n(0, bufferedReader));
                    LinkedHashMap<String, String> linkedHashMap = this.ongoingSegment;
                    Iterator it = aVar.iterator();
                    while (it.hasNext()) {
                        List listH0 = o.h0((String) it.next(), new String[]{"="}, 2);
                        linkedHashMap.put((String) listH0.get(0), (String) listH0.get(1));
                    }
                    bufferedReader.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        k2.a.i(bufferedReader, th);
                        throw th2;
                    }
                }
            }
            if (str2 == null) {
                this.ongoingSegment.remove(str);
            } else {
                this.ongoingSegment.put(str, str2);
            }
            File ongoingSegmentFile$sentry_android_replay_release4 = getOngoingSegmentFile$sentry_android_replay_release();
            if (ongoingSegmentFile$sentry_android_replay_release4 != null) {
                Set<Map.Entry<String, String>> setEntrySet = this.ongoingSegment.entrySet();
                i.d(setEntrySet, "<get-entries>(...)");
                String strW = g.w(setEntrySet, "\n", null, null, ReplayCache$persistSegmentValues$1$2.INSTANCE, 30);
                Charset charset = T3.a.f2007a;
                i.e(strW, "text");
                i.e(charset, "charset");
                FileOutputStream fileOutputStream = new FileOutputStream(ongoingSegmentFile$sentry_android_replay_release4);
                try {
                    l.T(fileOutputStream, strW, charset);
                    fileOutputStream.close();
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        k2.a.i(fileOutputStream, th3);
                        throw th4;
                    }
                }
            }
            p000a.a.v(iSentryLifecycleTokenAcquire, null);
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                p000a.a.v(iSentryLifecycleTokenAcquire, th5);
                throw th6;
            }
        }
    }

    public final String rotate$sentry_android_replay_release(long j4) throws Exception {
        r rVar = new r();
        ISentryLifecycleToken iSentryLifecycleTokenAcquire = this.framesLock.acquire();
        try {
            m.q(this.frames, new ReplayCache$rotate$1$1(j4, this, rVar));
            p000a.a.v(iSentryLifecycleTokenAcquire, null);
            return (String) rVar.f900k;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                p000a.a.v(iSentryLifecycleTokenAcquire, th);
                throw th2;
            }
        }
    }
}
