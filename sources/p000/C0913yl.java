package p000;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import org.chromium.support_lib_boundary.ProfileBoundaryInterface;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;
import org.chromium.support_lib_boundary.ScriptHandlerBoundaryInterface;

/* JADX INFO: renamed from: yl */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0913yl {

    /* JADX INFO: renamed from: a */
    public final WebView f42002a;

    /* JADX INFO: renamed from: b */
    public final jv3 f42003b;

    /* JADX INFO: renamed from: c */
    public final a53 f42004c;

    /* JADX INFO: renamed from: d */
    public final a53 f42005d;

    /* JADX INFO: renamed from: e */
    public final a53 f42006e;

    /* JADX INFO: renamed from: f */
    public boolean f42007f;

    /* JADX INFO: renamed from: g */
    public boolean f42008g;

    /* JADX INFO: renamed from: h */
    public s58 f42009h;

    /* JADX INFO: renamed from: i */
    public bw3 f42010i;

    /* JADX INFO: renamed from: j */
    public String f42011j;

    /* JADX INFO: renamed from: k */
    public final LinkedHashSet f42012k;

    public C0913yl(WebView webView, jv3 jv3Var, a53 a53Var, a53 a53Var2, a53 a53Var3) {
        jv3Var.getClass();
        this.f42002a = webView;
        this.f42003b = jv3Var;
        this.f42004c = a53Var;
        this.f42005d = a53Var2;
        this.f42006e = a53Var3;
        this.f42010i = new bw3(7, null);
        this.f42012k = new LinkedHashSet();
    }

    /* JADX INFO: renamed from: d */
    public static void m12663d(C0913yl c0913yl, int i) {
        c0913yl.m12666c(c0913yl.f42010i.f3340c, (i & 1) != 0 ? c0913yl.f42010i.f3339b : false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [s58] */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX INFO: renamed from: a */
    public final void m12664a() {
        WebView webView = this.f42002a;
        if (this.f42008g) {
            return;
        }
        this.f42008g = true;
        ?? r2 = 0;
        ViewGroup viewGroup = null;
        this.f42006e.mo37c(null);
        LinkedHashSet linkedHashSet = this.f42012k;
        for (WebView webView2 : xb1.m12040T0(linkedHashSet)) {
            if (linkedHashSet.remove(webView2)) {
                webView2.stopLoading();
                webView2.setWebViewClient(new WebViewClient());
                webView2.destroy();
            }
        }
        try {
            s58 s58Var = this.f42009h;
            if (s58Var != null) {
                s58Var.m9613W();
            }
        } finally {
            this.f42009h = null;
            webView.stopLoading();
            webView.setWebChromeClient(new WebChromeClient());
            webView.setWebViewClient(new WebViewClient());
            webView.onPause();
            ViewParent parent = webView.getParent();
            r2 = parent instanceof ViewGroup ? (ViewGroup) parent : 0;
            if (r2 != 0) {
                r2.removeView(webView);
            }
            webView.destroy();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m12665b(String str) {
        if (this.f42008g || this.f42009h == null) {
            return;
        }
        this.f42011j = str;
        m12666c(null, true);
        this.f42002a.loadUrl(str);
    }

    /* JADX INFO: renamed from: c */
    public final void m12666c(String str, boolean z) {
        if (this.f42008g) {
            return;
        }
        bw3 bw3Var = new bw3(str, this.f42002a.canGoBack(), z);
        this.f42010i = bw3Var;
        this.f42004c.mo37c(bw3Var);
    }

    /* JADX INFO: renamed from: e */
    public final void m12667e(WebView webView, String str) {
        if (!this.f42008g && yb4.m12581k(str)) {
            m12665b(str);
        }
        if (this.f42012k.remove(webView)) {
            webView.stopLoading();
            webView.setWebViewClient(new WebViewClient());
            webView.destroy();
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m12668f(String str, boolean z) {
        if (!this.f42008g) {
            if (yb4.m12581k(str)) {
                if (z) {
                    this.f42011j = str;
                }
                return false;
            }
            if (z) {
                m12666c(jd4.m5641b(mc4.f21411Nc, new Object[0]), false);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final void m12669g() {
        String str;
        String strM8084J;
        if (this.f42007f || this.f42008g) {
            return;
        }
        this.f42007f = true;
        jv3 jv3Var = this.f42003b;
        jv3Var.getClass();
        int iOrdinal = jv3Var.ordinal();
        s58 s58Var = null;
        if (iOrdinal == 0) {
            str = "https://accounts.spotify.com/ru/login?continue=https%3A%2F%2Fopen.spotify.com%2F";
        } else if (iOrdinal == 1) {
            str = null;
        } else if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                fr2.m3615n();
                return;
            }
            str = null;
        } else {
            str = "https://passport.yandex.ru/pwl-yandex/auth/add?retpath=https%3A%2F%2Fmusic.yandex.ru%2F%3Fncrnd%3D91536&origin=music&lang=ru";
        }
        if (str == null) {
            m12666c(jd4.m5641b(mc4.f21245Cb, new Object[0]), false);
            return;
        }
        C0867xc c0867xc = new C0867xc(this, (byte) 1);
        boolean zM9895b = sl9.m9895b("WEB_MESSAGE_LISTENER");
        WebView webView = this.f42002a;
        if (zM9895b && sl9.m9895b("DOCUMENT_START_SCRIPT") && sl9.m9895b("MULTI_PROFILE")) {
            List<String> listM12791E = z14.m12791E(jv3Var);
            ArrayList arrayList = new ArrayList();
            for (String str2 : listM12791E) {
                xb1.m12045Y(arrayList, zl5.m13005E(wv8.m11686e("https://", str2), wv8.m11686e("https://*.", str2)));
            }
            Set setM12046Y0 = xb1.m12046Y0(arrayList);
            if (!setM12046Y0.isEmpty()) {
                rl9 rl9Var = sl9.f32527g;
                if (!rl9Var.mo8199b()) {
                    throw sl9.m9894a();
                }
                vk1 vk1Var = vk1.f37207l;
                if (vk1Var == null) {
                    vk1Var = new vk1(ul9.f35870a.getProfileStore());
                    vk1.f37207l = vk1Var;
                }
                ProfileStoreBoundaryInterface profileStoreBoundaryInterface = (ProfileStoreBoundaryInterface) vk1Var.f37208i;
                if (!rl9Var.mo8199b()) {
                    throw sl9.m9894a();
                }
                List<String> allProfileNames = profileStoreBoundaryInterface.getAllProfileNames();
                allProfileNames.getClass();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : allProfileNames) {
                    String str3 = (String) obj;
                    str3.getClass();
                    if (ul8.m10761Y(str3, "lane-import-auth-", false)) {
                        arrayList2.add(obj);
                    }
                }
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    String str4 = (String) obj2;
                    try {
                        if (!sl9.f32527g.mo8199b()) {
                            throw sl9.m9894a();
                        }
                        profileStoreBoundaryInterface.deleteProfile(str4);
                    } catch (IllegalStateException unused) {
                    }
                }
                String str5 = "lane-import-auth-" + UUID.randomUUID();
                WeakHashMap weakHashMap = pl9.f27482a;
                rl9 rl9Var2 = sl9.f32527g;
                if (!rl9Var2.mo8199b()) {
                    throw sl9.m9894a();
                }
                pl9.m8450a(webView).f37257a.setProfile(str5);
                if (!rl9Var2.mo8199b()) {
                    throw sl9.m9894a();
                }
                b0a b0aVar = new b0a((ProfileBoundaryInterface) hz0.m4774f0(ProfileBoundaryInterface.class, pl9.m8450a(webView).f37257a.getProfile()));
                b0aVar.m809p().setAcceptCookie(true);
                b0aVar.m809p().setAcceptThirdPartyCookies(webView, true);
                C0161e9 c0161e9 = new C0161e9(c0867xc, (byte) 23);
                if (!sl9.f32525e.mo8199b()) {
                    throw sl9.m9894a();
                }
                pl9.m8450a(webView).f37257a.addWebMessageListener("__laneImportNative", (String[]) setM12046Y0.toArray(new String[0]), new gz0(new jl9(c0161e9, (byte) 0)));
                List listM12791E2 = z14.m12791E(jv3Var);
                if (listM12791E2.isEmpty()) {
                    strM8084J = "";
                } else {
                    ArrayList arrayList3 = new ArrayList(yb1.m12566V(listM12791E2, 10));
                    Iterator it = listM12791E2.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(c54.m1587c((String) it.next()));
                    }
                    strM8084J = ol8.m8084J("\n(function () {\n  var hosts = " + new g44(arrayList3).toString() + ";\n  if (window.top !== window || window.__laneImportNetworkObserverInstalled || !parsedUrl(window.location.href)) return;\n  window.__laneImportNetworkObserverInstalled = true;\n  var maxBytes = 262144;\n  var activeReaders = 0;\n  var encoder = typeof TextEncoder === 'function' ? new TextEncoder() : null;\n  var decoder = typeof TextDecoder === 'function' ? new TextDecoder('utf-8') : null;\n\n  function parsedUrl(value) {\n    try {\n      var raw = String(value);\n      if (raw.length > 8192) return null;\n      var url = new URL(raw, document.baseURI);\n      if (url.protocol !== 'https:' || url.username || url.password || (url.port && url.port !== '443')) return null;\n      if (url.href.length > 8192) return null;\n      var host = url.hostname.toLowerCase();\n      if (!hosts.some(function (suffix) { return host === suffix || host.endsWith('.' + suffix); })) return null;\n      return url;\n    } catch (_) { return null; }\n  }\n  function sensitive(url) {\n    var host = url.hostname.toLowerCase();\n    var path = url.pathname.toLowerCase();\n    try { path = decodeURIComponent(path); } catch (_) { }\n    return host === 'accounts.spotify.com' || host.startsWith('passport.yandex.') ||\n      /(?:^|\\/)(?:oauth|oauth2|token)(?:\\/|$)/.test(path) || path === '/api/token';\n  }\n  function byteLength(value) {\n    if (encoder) return encoder.encode(value).length;\n    var length = 0;\n    for (var i = 0; i < value.length; i++) {\n      var code = value.charCodeAt(i);\n      if (code < 128) length++;\n      else if (code < 2048) length += 2;\n      else if (code >= 0xD800 && code <= 0xDBFF && i + 1 < value.length && value.charCodeAt(i + 1) >= 0xDC00 && value.charCodeAt(i + 1) <= 0xDFFF) { length += 4; i++; }\n      else length += 3;\n    }\n    return length;\n  }\n  function clip(value, budget) {\n    value = String(value);\n    var bytes = 0;\n    var index = 0;\n    while (index < value.length) {\n      var code = value.charCodeAt(index);\n      var characters = 1;\n      var size = code < 128 ? 1 : code < 2048 ? 2 : 3;\n      if (code >= 0xD800 && code <= 0xDBFF && index + 1 < value.length && value.charCodeAt(index + 1) >= 0xDC00 && value.charCodeAt(index + 1) <= 0xDFFF) { size = 4; characters = 2; }\n      if (bytes + size > budget) break;\n      bytes += size;\n      index += characters;\n    }\n    return { text: value.slice(0, index), truncated: index < value.length };\n  }\n  function captureHeaders(source) {\n    var result = {};\n    var remaining = 16384;\n    var count = 0;\n    try {\n      var headers = new Headers(source || undefined);\n      headers.forEach(function (value, key) {\n        var name = key.toLowerCase();\n        if (count >= 32 || remaining <= 0 || name === 'cookie' || name === 'cookie2' || name === 'set-cookie' || name === 'proxy-authorization') return;\n        key = clip(key, 256).text;\n        value = clip(value, Math.min(4096, remaining - byteLength(key))).text;\n        var size = byteLength(key) + byteLength(value);\n        if (size <= remaining && key) { result[key] = value; remaining -= size; count++; }\n      });\n    } catch (_) { }\n    return result;\n  }\n  function metadata(transport, method, value, headers) {\n    var url = parsedUrl(value);\n    if (!url) return null;\n    var privateRequest = sensitive(url);\n    return {\n      transport: transport, method: String(method || 'GET').toUpperCase().slice(0, 32),\n      url: url.href, status: 0, requestHeaders: privateRequest ? {} : captureHeaders(headers),\n      responseHeaders: {}, responseBody: null, responseBodyTruncated: false,\n      privateRequest: privateRequest\n    };\n  }\n  function post(event) {\n    if (!event) return;\n    try {\n      delete event.privateRequest;\n      var payload = JSON.stringify(event);\n      if (payload.length <= 1100000 && typeof window.__laneImportPostMessage === 'function') window.__laneImportPostMessage(payload);\n    } catch (_) { }\n  }\n  function textType(type) {\n    type = String(type || '').split(';')[0].trim().toLowerCase();\n    return type.startsWith('text/') || type === 'application/json' || type.endsWith('+json');\n  }\n  function cancelReader(reader) {\n    try { var cancellation = reader.cancel(); if (cancellation && cancellation.catch) cancellation.catch(function () {}); } catch (_) { }\n  }\n  function readBounded(response) {\n    return new Promise(function (resolve) {\n      var reader;\n      try {\n        var copy = response.clone();\n        if (!copy.body || typeof copy.body.getReader !== 'function' || !decoder) { if (copy.body) copy.body.cancel().catch(function () {}); resolve(null); return; }\n        reader = copy.body.getReader();\n      } catch (_) { resolve(null); return; }\n      var chunks = [];\n      var size = 0;\n      var finished = false;\n      var timer = setTimeout(function () { complete(null); }, 3000);\n      function complete(result) {\n        if (finished) return;\n        finished = true;\n        clearTimeout(timer);\n        cancelReader(reader);\n        resolve(result);\n      }\n      function finishBody(truncated) {\n        var bytes = new Uint8Array(size);\n        var offset = 0;\n        chunks.forEach(function (chunk) { bytes.set(chunk, offset); offset += chunk.length; });\n        var body = decoder.decode(bytes);\n        if (truncated && body.endsWith('\\uFFFD')) body = body.slice(0, -1);\n        var bounded = clip(body, maxBytes);\n        complete({text: bounded.text, truncated: truncated || bounded.truncated});\n      }\n      function step() {\n        reader.read().then(function (part) {\n          if (finished) return;\n          if (part.done) { finishBody(false); return; }\n          var bytes = part.value;\n          var remaining = maxBytes - size;\n          if (bytes.length > remaining) {\n            if (remaining > 0) { chunks.push(bytes.slice(0, remaining)); size += remaining; }\n            finishBody(true);\n            return;\n          }\n          if (bytes.length) { chunks.push(bytes.slice()); size += bytes.length; }\n          step();\n        }, function () { complete(null); });\n      }\n      step();\n    });\n  }\n  function observeResponse(event, response) {\n    event.status = Number(response.status) || 0;\n    if (event.privateRequest || (response.url && !parsedUrl(response.url))) { event.requestHeaders = {}; post(event); return; }\n    event.responseHeaders = captureHeaders(response.headers);\n    if (!textType(response.headers.get('content-type')) || activeReaders >= 8) { post(event); return; }\n    activeReaders++;\n    readBounded(response).then(function (body) {\n      activeReaders--;\n      if (body) { event.responseBody = body.text; event.responseBodyTruncated = body.truncated; }\n      post(event);\n    }, function () { activeReaders--; post(event); });\n  }\n  var originalFetch = window.fetch;\n  if (typeof originalFetch === 'function') {\n    window.fetch = function (input, init) {\n      var event = null;\n      try { event = metadata('fetch', init && init.method || input && input.method, typeof input === 'string' || input instanceof URL ? input : input.url, init && init.headers !== undefined ? init.headers : input && input.headers); } catch (_) { }\n      var result;\n      try { result = originalFetch.apply(this, arguments); }\n      catch (error) { if (event) { if (!event.privateRequest) event.error = error && error.name === 'AbortError' ? 'aborted' : 'network'; post(event); } throw error; }\n      if (event && result && typeof result.then === 'function') {\n        result.then(function (response) { try { observeResponse(event, response); } catch (_) { post(event); } }, function (error) { if (!event.privateRequest) event.error = error && error.name === 'AbortError' ? 'aborted' : 'network'; post(event); });\n      }\n      return result;\n    };\n  }\n  function boundedJson(value) {\n    var pieces = [];\n    var remaining = maxBytes;\n    var truncated = false;\n    var nodes = 0;\n    function write(text) {\n      var part = clip(text, remaining);\n      pieces.push(part.text);\n      remaining -= byteLength(part.text);\n      truncated = truncated || part.truncated;\n    }\n    function visit(item, depth) {\n      if (!remaining || depth > 32 || ++nodes > 10000) { truncated = true; return; }\n      if (item === null) { write('null'); return; }\n      if (typeof item !== 'object') { var part = typeof item === 'string' ? clip(item, remaining) : null; if (part && part.truncated) truncated = true; write(JSON.stringify(part ? part.text : item) || 'null'); return; }\n      var array = Array.isArray(item);\n      write(array ? '[' : '{');\n      var first = true;\n      for (var key in item) {\n        if (!Object.prototype.hasOwnProperty.call(item, key)) continue;\n        if (!remaining || truncated) { truncated = true; break; }\n        if (!first) write(',');\n        first = false;\n        if (!array) write(JSON.stringify(clip(key, remaining).text) + ':');\n        visit(item[key], depth + 1);\n      }\n      write(array ? ']' : '}');\n    }\n    try { visit(value, 0); return {text: pieces.join(''), truncated: truncated}; } catch (_) { return null; }\n  }\n  var xhrPrototype = window.XMLHttpRequest && window.XMLHttpRequest.prototype;\n  if (xhrPrototype) {\n    var states = new WeakMap();\n    var observedXhrs = new WeakSet();\n    var originalOpen = xhrPrototype.open;\n    var originalHeader = xhrPrototype.setRequestHeader;\n    var originalSend = xhrPrototype.send;\n    xhrPrototype.open = function (method, url) {\n      var result = originalOpen.apply(this, arguments);\n      var target = parsedUrl(url);\n      states.set(this, {method: method, url: url, headers: target && !sensitive(target) ? {} : null, headerBytes: 0});\n      return result;\n    };\n    xhrPrototype.setRequestHeader = function (name, value) {\n      var result = originalHeader.apply(this, arguments);\n      var state = states.get(this);\n      if (state && state.headers && state.headerBytes < 16384) {\n        name = clip(name, 256).text.toLowerCase();\n        if (Object.keys(state.headers).length < 32 || Object.prototype.hasOwnProperty.call(state.headers, name)) {\n          var previous = state.headers[name];\n          var combined = (previous ? previous + ', ' : '') + clip(value, 4096).text;\n          var bounded = clip(combined, Math.min(4096, 16384 - state.headerBytes)).text;\n          state.headers[name] = bounded;\n          state.headerBytes += byteLength(name) + byteLength(bounded);\n        }\n      }\n      return result;\n    };\n    xhrPrototype.send = function () {\n      var xhr = this;\n      var state = states.get(xhr);\n      var event = state ? metadata('xhr', state.method, state.url, state.headers) : null;\n      if (event) {\n        state.event = event;\n        if (!observedXhrs.has(xhr)) {\n          observedXhrs.add(xhr);\n          xhr.addEventListener('loadend', function () {\n            var current = states.get(xhr);\n            if (!current || !current.event) return;\n            var completed = current.event;\n            current.event = null;\n            try {\n              completed.status = Number(xhr.status) || 0;\n              if (!completed.privateRequest && (!xhr.responseURL || parsedUrl(xhr.responseURL))) {\n                var raw = clip(xhr.getAllResponseHeaders() || '', 16384).text;\n                var headers = {};\n                raw.split(/\\r?\\n/).slice(0, 32).forEach(function (line) { var split = line.indexOf(':'); if (split > 0) headers[line.slice(0, split).trim()] = line.slice(split + 1).trim(); });\n                completed.responseHeaders = captureHeaders(headers);\n                var body = null;\n                if (xhr.responseType === 'json') body = boundedJson(xhr.response);\n                else if ((!xhr.responseType || xhr.responseType === 'text') && textType(completed.responseHeaders['content-type'])) body = clip(xhr.responseText || '', maxBytes);\n                if (body) { completed.responseBody = body.text; completed.responseBodyTruncated = body.truncated; }\n                if (!completed.status) completed.error = 'network';\n              } else completed.requestHeaders = {};\n            } catch (_) { }\n            post(completed);\n          });\n        }\n      }\n      try { return originalSend.apply(this, arguments); }\n      catch (error) { if (event) { state.event = null; if (!event.privateRequest) event.error = error && error.name === 'AbortError' ? 'aborted' : 'network'; post(event); } throw error; }\n    };\n  }\n})();\n    ");
                }
                String strConcat = "(function() {\n    if (window !== window.top) return;\n    window.__laneImportPostMessage = function(payload) {\n        if (typeof payload === 'string') window.__laneImportNative.postMessage(payload);\n    };\n})();\n".concat(strM8084J);
                if (!sl9.f32526f.mo8199b()) {
                    throw sl9.m9894a();
                }
                s58Var = new s58(str5, b0aVar, new rg2((ScriptHandlerBoundaryInterface) hz0.m4774f0(ScriptHandlerBoundaryInterface.class, pl9.m8450a(webView).f37257a.addDocumentStartJavaScript(strConcat, (String[]) setM12046Y0.toArray(new String[0]))), (byte) 19), webView, (byte) 24);
            }
        }
        this.f42009h = s58Var;
        if (s58Var == null) {
            m12666c(jd4.m5641b(mc4.f21946wd, new Object[0]), false);
            return;
        }
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setMixedContentMode(1);
        settings.setSafeBrowsingEnabled(true);
        settings.setGeolocationEnabled(false);
        settings.setMediaPlaybackRequiresUserGesture(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(false);
        settings.setSupportMultipleWindows(true);
        webView.setBackgroundColor(-16777216);
        webView.setFocusable(true);
        webView.setFocusableInTouchMode(true);
        webView.setWebViewClient(new C0839wl(this, (byte) 0));
        webView.setWebChromeClient(new C0876xl(this));
        this.f42006e.mo37c(this);
        m12665b(str);
    }
}
