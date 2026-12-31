package io.sentry.android.replay;

import K3.f;
import K3.i;
import K3.j;
import Q3.c;
import T3.e;
import T3.g;
import T3.o;
import androidx.compose.runtime.internal.StabilityInferred;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.ReplayBreadcrumbConverter;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryLevel;
import io.sentry.SentryLogEvent;
import io.sentry.SentryOptions;
import io.sentry.SpanDataConvention;
import io.sentry.TypeCheckHint;
import io.sentry.protocol.Device;
import io.sentry.protocol.Request;
import io.sentry.protocol.Response;
import io.sentry.protocol.SentryThread;
import io.sentry.rrweb.RRWebBreadcrumbEvent;
import io.sentry.rrweb.RRWebEvent;
import io.sentry.rrweb.RRWebOptionsEvent;
import io.sentry.rrweb.RRWebSpanEvent;
import io.sentry.rrweb.RRWebVideoEvent;
import io.sentry.util.network.NetworkBody;
import io.sentry.util.network.NetworkRequestData;
import io.sentry.util.network.ReplayNetworkRequestOrResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.regex.Matcher;
import kotlin.jvm.functions.Function1;
import p093w.k;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public class DefaultReplayBreadcrumbConverter implements ReplayBreadcrumbConverter {
    private static final int MAX_HTTP_NETWORK_DETAILS = 32;
    private static final p097w3.a snakecasePattern$delegate;
    private static final HashSet<String> supportedNetworkData;
    private final Map<Breadcrumb, NetworkRequestData> httpNetworkDetails;
    private String lastConnectivityState;
    private SentryOptions options;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final g getSnakecasePattern() {
            return (g) DefaultReplayBreadcrumbConverter.snakecasePattern$delegate.getValue();
        }

        private Companion() {
        }
    }

    public final class ReplayBeforeBreadcrumbCallback implements SentryOptions.BeforeBreadcrumbCallback {
        private final SentryOptions.BeforeBreadcrumbCallback delegate;

        public ReplayBeforeBreadcrumbCallback(SentryOptions.BeforeBreadcrumbCallback beforeBreadcrumbCallback) {
            this.delegate = beforeBreadcrumbCallback;
        }

        private final NetworkRequestData extractNetworkRequestDataFromHint(Breadcrumb breadcrumb, Hint hint) {
            if (!i.a(breadcrumb.getType(), "http") && !i.a(breadcrumb.getCategory(), "http")) {
                return null;
            }
            Object obj = hint.get(TypeCheckHint.SENTRY_REPLAY_NETWORK_DETAILS);
            if (obj instanceof NetworkRequestData) {
                return (NetworkRequestData) obj;
            }
            return null;
        }

        @Override // io.sentry.SentryOptions.BeforeBreadcrumbCallback
        public Breadcrumb execute(Breadcrumb breadcrumb, Hint hint) {
            i.e(breadcrumb, RRWebBreadcrumbEvent.EVENT_TAG);
            i.e(hint, "hint");
            SentryOptions.BeforeBreadcrumbCallback beforeBreadcrumbCallback = this.delegate;
            if (beforeBreadcrumbCallback != null) {
                breadcrumb = beforeBreadcrumbCallback.execute(breadcrumb, hint);
            }
            if (breadcrumb != null) {
                DefaultReplayBreadcrumbConverter defaultReplayBreadcrumbConverter = DefaultReplayBreadcrumbConverter.this;
                NetworkRequestData networkRequestDataExtractNetworkRequestDataFromHint = extractNetworkRequestDataFromHint(breadcrumb, hint);
                if (networkRequestDataExtractNetworkRequestDataFromHint != null) {
                    Map map = defaultReplayBreadcrumbConverter.httpNetworkDetails;
                    i.d(map, "access$getHttpNetworkDetails$p(...)");
                    map.put(breadcrumb, networkRequestDataExtractNetworkRequestDataFromHint);
                }
            }
            return breadcrumb;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.DefaultReplayBreadcrumbConverter$snakeToCamelCase$1, reason: invalid class name */
    public static final class AnonymousClass1 extends j implements Function1 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final CharSequence invoke(e eVar) {
            i.e(eVar, "it");
            String strGroup = ((T3.f) eVar).f2020a.group();
            i.d(strGroup, "group(...)");
            if (strGroup.length() == 0) {
                throw new NoSuchElementException("Char sequence is empty.");
            }
            String upperCase = String.valueOf(strGroup.charAt(o.V(strGroup))).toUpperCase(Locale.ROOT);
            i.d(upperCase, "toUpperCase(...)");
            return upperCase;
        }
    }

    static {
        p097w3.b[] bVarArr = p097w3.b.f9079k;
        snakecasePattern$delegate = k.g(DefaultReplayBreadcrumbConverter$Companion$snakecasePattern$2.INSTANCE);
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add(Response.JsonKeys.STATUS_CODE);
        hashSet.add(Request.JsonKeys.METHOD);
        hashSet.add("response_content_length");
        hashSet.add("request_content_length");
        hashSet.add(SpanDataConvention.HTTP_RESPONSE_CONTENT_LENGTH_KEY);
        hashSet.add("http.request_content_length");
        supportedNetworkData = hashSet;
    }

    public DefaultReplayBreadcrumbConverter() {
        this.httpNetworkDetails = Collections.synchronizedMap(new LinkedHashMap<Breadcrumb, NetworkRequestData>() { // from class: io.sentry.android.replay.DefaultReplayBreadcrumbConverter$httpNetworkDetails$1
            public /* bridge */ boolean containsKey(Breadcrumb breadcrumb) {
                return super.containsKey((Object) breadcrumb);
            }

            public /* bridge */ boolean containsValue(NetworkRequestData networkRequestData) {
                return super.containsValue((Object) networkRequestData);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<Breadcrumb, NetworkRequestData>> entrySet() {
                return getEntries();
            }

            public /* bridge */ NetworkRequestData get(Breadcrumb breadcrumb) {
                return (NetworkRequestData) super.get((Object) breadcrumb);
            }

            public /* bridge */ Set<Map.Entry<Breadcrumb, NetworkRequestData>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<Breadcrumb> getKeys() {
                return super.keySet();
            }

            public /* bridge */ NetworkRequestData getOrDefault(Breadcrumb breadcrumb, NetworkRequestData networkRequestData) {
                return (NetworkRequestData) super.getOrDefault((Object) breadcrumb, networkRequestData);
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection<NetworkRequestData> getValues() {
                return super.values();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Breadcrumb> keySet() {
                return getKeys();
            }

            public /* bridge */ NetworkRequestData remove(Breadcrumb breadcrumb) {
                return (NetworkRequestData) super.remove((Object) breadcrumb);
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<Breadcrumb, NetworkRequestData> entry) {
                return size() > 32;
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<NetworkRequestData> values() {
                return getValues();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (obj instanceof Breadcrumb) {
                    return containsKey((Breadcrumb) obj);
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (obj instanceof NetworkRequestData) {
                    return containsValue((NetworkRequestData) obj);
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ NetworkRequestData get(Object obj) {
                if (obj instanceof Breadcrumb) {
                    return get((Breadcrumb) obj);
                }
                return null;
            }

            public final /* bridge */ NetworkRequestData getOrDefault(Object obj, NetworkRequestData networkRequestData) {
                return !(obj instanceof Breadcrumb) ? networkRequestData : getOrDefault((Breadcrumb) obj, networkRequestData);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ NetworkRequestData remove(Object obj) {
                if (obj instanceof Breadcrumb) {
                    return remove((Breadcrumb) obj);
                }
                return null;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                if (obj instanceof Breadcrumb) {
                    return get((Breadcrumb) obj);
                }
                return null;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                return !(obj instanceof Breadcrumb) ? obj2 : getOrDefault((Breadcrumb) obj, (NetworkRequestData) obj2);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                if (obj instanceof Breadcrumb) {
                    return remove((Breadcrumb) obj);
                }
                return null;
            }

            public /* bridge */ boolean remove(Breadcrumb breadcrumb, NetworkRequestData networkRequestData) {
                return super.remove((Object) breadcrumb, (Object) networkRequestData);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if ((obj instanceof Breadcrumb) && (obj2 instanceof NetworkRequestData)) {
                    return remove((Breadcrumb) obj, (NetworkRequestData) obj2);
                }
                return false;
            }
        });
    }

    private final boolean isValidForRRWebSpan(Breadcrumb breadcrumb) {
        Object obj = breadcrumb.getData().get("url");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null || str.length() == 0) {
            return false;
        }
        Map<String, Object> data = breadcrumb.getData();
        i.d(data, "getData(...)");
        if (!data.containsKey(SpanDataConvention.HTTP_START_TIMESTAMP)) {
            return false;
        }
        Map<String, Object> data2 = breadcrumb.getData();
        i.d(data2, "getData(...)");
        return data2.containsKey(SpanDataConvention.HTTP_END_TIMESTAMP);
    }

    private final String snakeToCamelCase(String str) {
        g snakecasePattern = Companion.getSnakecasePattern();
        AnonymousClass1 anonymousClass1 = AnonymousClass1.INSTANCE;
        snakecasePattern.getClass();
        i.e(str, "input");
        i.e(anonymousClass1, "transform");
        Matcher matcher = snakecasePattern.f2022k.matcher(str);
        i.d(matcher, "matcher(...)");
        T3.f fVar = !matcher.find(0) ? null : new T3.f(matcher, str);
        if (fVar == null) {
            return str.toString();
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        int i4 = 0;
        do {
            Matcher matcher2 = fVar.f2020a;
            int iStart = matcher2.start();
            int iEnd = matcher2.end();
            sb.append((CharSequence) str, i4, (iEnd <= Integer.MIN_VALUE ? c.n : new c(iStart, iEnd - 1, 1)).f1410k);
            sb.append((CharSequence) anonymousClass1.invoke((Object) fVar));
            int iStart2 = matcher2.start();
            int iEnd2 = matcher2.end();
            i4 = (iEnd2 <= Integer.MIN_VALUE ? c.n : new c(iStart2, iEnd2 - 1, 1)).f1411l + 1;
            CharSequence charSequence = fVar.f2021b;
            int iEnd3 = matcher2.end() + (matcher2.end() != matcher2.start() ? 0 : 1);
            if (iEnd3 <= charSequence.length()) {
                Matcher matcher3 = matcher2.pattern().matcher(charSequence);
                i.d(matcher3, "matcher(...)");
                fVar = !matcher3.find(iEnd3) ? null : new T3.f(matcher3, charSequence);
            } else {
                fVar = null;
            }
            if (i4 >= length) {
                break;
            }
        } while (fVar != null);
        if (i4 < length) {
            sb.append((CharSequence) str, i4, length);
        }
        String string = sb.toString();
        i.d(string, "toString(...)");
        return string;
    }

    private final RRWebSpanEvent toRRWebSpanEvent(Breadcrumb breadcrumb) {
        double dLongValue;
        double dLongValue2;
        Object obj = breadcrumb.getData().get(SpanDataConvention.HTTP_START_TIMESTAMP);
        Object obj2 = breadcrumb.getData().get(SpanDataConvention.HTTP_END_TIMESTAMP);
        RRWebSpanEvent rRWebSpanEvent = new RRWebSpanEvent();
        rRWebSpanEvent.setTimestamp(breadcrumb.getTimestamp().getTime());
        rRWebSpanEvent.setOp("resource.http");
        Object obj3 = breadcrumb.getData().get("url");
        i.c(obj3, "null cannot be cast to non-null type kotlin.String");
        rRWebSpanEvent.setDescription((String) obj3);
        if (obj instanceof Double) {
            dLongValue = ((Number) obj).doubleValue();
        } else {
            i.c(obj, "null cannot be cast to non-null type kotlin.Long");
            dLongValue = ((Long) obj).longValue();
        }
        rRWebSpanEvent.setStartTimestamp(dLongValue / 1000.0d);
        if (obj2 instanceof Double) {
            dLongValue2 = ((Number) obj2).doubleValue();
        } else {
            i.c(obj2, "null cannot be cast to non-null type kotlin.Long");
            dLongValue2 = ((Long) obj2).longValue();
        }
        rRWebSpanEvent.setEndTimestamp(dLongValue2 / 1000.0d);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        NetworkRequestData networkRequestDataRemove = this.httpNetworkDetails.remove(breadcrumb);
        if (networkRequestDataRemove != null) {
            String method = networkRequestDataRemove.getMethod();
            if (method != null) {
                linkedHashMap.put(Request.JsonKeys.METHOD, method);
            }
            Integer statusCode = networkRequestDataRemove.getStatusCode();
            if (statusCode != null) {
                linkedHashMap.put("statusCode", statusCode);
            }
            Long requestBodySize = networkRequestDataRemove.getRequestBodySize();
            if (requestBodySize != null) {
                linkedHashMap.put("requestBodySize", requestBodySize);
            }
            Long responseBodySize = networkRequestDataRemove.getResponseBodySize();
            if (responseBodySize != null) {
                linkedHashMap.put("responseBodySize", responseBodySize);
            }
            ReplayNetworkRequestOrResponse request = networkRequestDataRemove.getRequest();
            if (request != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                Long size = request.getSize();
                if (size != null) {
                    linkedHashMap2.put(RRWebVideoEvent.JsonKeys.SIZE, size);
                }
                NetworkBody body = request.getBody();
                if (body != null) {
                    linkedHashMap2.put(SentryLogEvent.JsonKeys.BODY, body.getBody());
                    List<NetworkBody.NetworkBodyWarning> warnings = body.getWarnings();
                    if (warnings != null) {
                        ArrayList arrayList = new ArrayList(p100x3.i.p(warnings));
                        Iterator<T> it = warnings.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((NetworkBody.NetworkBodyWarning) it.next()).getValue());
                        }
                        linkedHashMap2.put("warnings", arrayList);
                    }
                }
                Map<String, String> headers = request.getHeaders();
                i.d(headers, "getHeaders(...)");
                if (!headers.isEmpty()) {
                    linkedHashMap2.put("headers", request.getHeaders());
                }
                if (!linkedHashMap2.isEmpty()) {
                    linkedHashMap.put(SentryBaseEvent.JsonKeys.REQUEST, linkedHashMap2);
                }
            }
            ReplayNetworkRequestOrResponse response = networkRequestDataRemove.getResponse();
            if (response != null) {
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                Long size2 = response.getSize();
                if (size2 != null) {
                    linkedHashMap3.put(RRWebVideoEvent.JsonKeys.SIZE, size2);
                }
                NetworkBody body2 = response.getBody();
                if (body2 != null) {
                    linkedHashMap3.put(SentryLogEvent.JsonKeys.BODY, body2.getBody());
                    List<NetworkBody.NetworkBodyWarning> warnings2 = body2.getWarnings();
                    if (warnings2 != null) {
                        ArrayList arrayList2 = new ArrayList(p100x3.i.p(warnings2));
                        Iterator<T> it2 = warnings2.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(((NetworkBody.NetworkBodyWarning) it2.next()).getValue());
                        }
                        linkedHashMap3.put("warnings", arrayList2);
                    }
                }
                Map<String, String> headers2 = response.getHeaders();
                i.d(headers2, "getHeaders(...)");
                if (!headers2.isEmpty()) {
                    linkedHashMap3.put("headers", response.getHeaders());
                }
                if (!linkedHashMap3.isEmpty()) {
                    linkedHashMap.put(Response.TYPE, linkedHashMap3);
                }
            }
        }
        Map<String, Object> data = breadcrumb.getData();
        i.d(data, "getData(...)");
        for (Map.Entry<String, Object> entry : data.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (supportedNetworkData.contains(key)) {
                i.b(key);
                linkedHashMap.put(snakeToCamelCase(o.j0(o.d0(key, "content_length", "body_size"), ".")), value);
            }
        }
        rRWebSpanEvent.setData(linkedHashMap);
        return rRWebSpanEvent;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c8  */
    @Override // io.sentry.ReplayBreadcrumbConverter
    public RRWebEvent convert(Breadcrumb breadcrumb) {
        String message;
        SentryLevel level;
        Object obj;
        String strK0;
        i.e(breadcrumb, RRWebBreadcrumbEvent.EVENT_TAG);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (i.a(breadcrumb.getCategory(), "http")) {
            if (isValidForRRWebSpan(breadcrumb)) {
                return toRRWebSpanEvent(breadcrumb);
            }
            return null;
        }
        String category = "navigation";
        if (i.a(breadcrumb.getType(), "navigation") && i.a(breadcrumb.getCategory(), "app.lifecycle")) {
            category = "app." + breadcrumb.getData().get(SentryThread.JsonKeys.STATE);
        } else if (i.a(breadcrumb.getType(), "navigation") && i.a(breadcrumb.getCategory(), "device.orientation")) {
            category = breadcrumb.getCategory();
            i.b(category);
            Object obj2 = breadcrumb.getData().get("position");
            if (!i.a(obj2, "landscape") && !i.a(obj2, "portrait")) {
                return null;
            }
            linkedHashMap.put("position", obj2);
        } else {
            if (!i.a(breadcrumb.getType(), "navigation")) {
                if (i.a(breadcrumb.getCategory(), "ui.click")) {
                    Object obj3 = breadcrumb.getData().get("view.id");
                    if (obj3 == null && (obj3 = breadcrumb.getData().get("view.tag")) == null) {
                        obj3 = breadcrumb.getData().get("view.class");
                    }
                    message = obj3 instanceof String ? (String) obj3 : null;
                    if (message == null) {
                        return null;
                    }
                    Map<String, Object> data = breadcrumb.getData();
                    i.d(data, "getData(...)");
                    linkedHashMap.putAll(data);
                    category = "ui.tap";
                    level = null;
                } else if (i.a(breadcrumb.getType(), "system") && i.a(breadcrumb.getCategory(), "network.event")) {
                    if (i.a(breadcrumb.getData().get("action"), "NETWORK_LOST")) {
                        obj = "offline";
                    } else {
                        Map<String, Object> data2 = breadcrumb.getData();
                        i.d(data2, "getData(...)");
                        if (!data2.containsKey("network_type")) {
                            return null;
                        }
                        Object obj4 = breadcrumb.getData().get("network_type");
                        String str = obj4 instanceof String ? (String) obj4 : null;
                        if (str == null || str.length() == 0) {
                            return null;
                        }
                        obj = breadcrumb.getData().get("network_type");
                    }
                    linkedHashMap.put(SentryThread.JsonKeys.STATE, obj);
                    if (i.a(this.lastConnectivityState, linkedHashMap.get(SentryThread.JsonKeys.STATE))) {
                        return null;
                    }
                    Object obj5 = linkedHashMap.get(SentryThread.JsonKeys.STATE);
                    this.lastConnectivityState = obj5 instanceof String ? (String) obj5 : null;
                    category = "device.connectivity";
                } else if (i.a(breadcrumb.getData().get("action"), "BATTERY_CHANGED")) {
                    Map<String, Object> data3 = breadcrumb.getData();
                    i.d(data3, "getData(...)");
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry<String, Object> entry : data3.entrySet()) {
                        String key = entry.getKey();
                        if (i.a(key, "level") || i.a(key, Device.JsonKeys.CHARGING)) {
                            linkedHashMap2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    linkedHashMap.putAll(linkedHashMap2);
                    category = "device.battery";
                } else {
                    category = breadcrumb.getCategory();
                    message = breadcrumb.getMessage();
                    level = breadcrumb.getLevel();
                    Map<String, Object> data4 = breadcrumb.getData();
                    i.d(data4, "getData(...)");
                    linkedHashMap.putAll(data4);
                }
                if (category == null && category.length() != 0) {
                    RRWebBreadcrumbEvent rRWebBreadcrumbEvent = new RRWebBreadcrumbEvent();
                    rRWebBreadcrumbEvent.setTimestamp(breadcrumb.getTimestamp().getTime());
                    rRWebBreadcrumbEvent.setBreadcrumbTimestamp(breadcrumb.getTimestamp().getTime() / 1000.0d);
                    rRWebBreadcrumbEvent.setBreadcrumbType("default");
                    rRWebBreadcrumbEvent.setCategory(category);
                    rRWebBreadcrumbEvent.setMessage(message);
                    rRWebBreadcrumbEvent.setLevel(level);
                    rRWebBreadcrumbEvent.setData(linkedHashMap);
                    return rRWebBreadcrumbEvent;
                }
            }
            if (i.a(breadcrumb.getData().get(SentryThread.JsonKeys.STATE), "resumed")) {
                Object obj6 = breadcrumb.getData().get("screen");
                String str2 = obj6 instanceof String ? (String) obj6 : null;
                if (str2 != null) {
                    strK0 = o.k0(str2, str2);
                } else {
                    strK0 = null;
                }
            } else {
                Map<String, Object> data5 = breadcrumb.getData();
                i.d(data5, "getData(...)");
                if (data5.containsKey("to")) {
                    Object obj7 = breadcrumb.getData().get("to");
                    if (obj7 instanceof String) {
                        strK0 = (String) obj7;
                    } else {
                        strK0 = null;
                    }
                } else {
                    strK0 = null;
                }
            }
            if (strK0 == null) {
                return null;
            }
            linkedHashMap.put("to", strK0);
        }
        message = null;
        level = null;
        return category == null ? null : null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DefaultReplayBreadcrumbConverter(SentryOptions sentryOptions) {
        this();
        i.e(sentryOptions, RRWebOptionsEvent.EVENT_TAG);
        this.options = sentryOptions;
        sentryOptions.setBeforeBreadcrumb(new ReplayBeforeBreadcrumbCallback(sentryOptions.getBeforeBreadcrumb()));
    }
}
