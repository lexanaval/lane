package p000;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sl9 {

    /* JADX INFO: renamed from: a */
    public static final C0516nw f32521a;

    /* JADX INFO: renamed from: b */
    public static final ql9 f32522b;

    /* JADX INFO: renamed from: c */
    public static final C0516nw f32523c;

    /* JADX INFO: renamed from: d */
    public static final C0516nw f32524d;

    /* JADX INFO: renamed from: e */
    public static final C0516nw f32525e;

    /* JADX INFO: renamed from: f */
    public static final C0516nw f32526f;

    /* JADX INFO: renamed from: g */
    public static final rl9 f32527g;

    /* JADX INFO: renamed from: h */
    public static final C0516nw f32528h;

    static {
        new C0516nw("VISUAL_STATE_CALLBACK", "VISUAL_STATE_CALLBACK", (byte) 0);
        new C0516nw("OFF_SCREEN_PRERASTER", "OFF_SCREEN_PRERASTER", (byte) 0);
        new C0516nw("SAFE_BROWSING_ENABLE", "SAFE_BROWSING_ENABLE", (byte) 4);
        new C0516nw("DISABLED_ACTION_MODE_MENU_ITEMS", "DISABLED_ACTION_MODE_MENU_ITEMS", (byte) 1);
        new C0516nw("START_SAFE_BROWSING", "START_SAFE_BROWSING", (byte) 5);
        new C0516nw("SAFE_BROWSING_WHITELIST", "SAFE_BROWSING_WHITELIST", (byte) 5);
        new C0516nw("SAFE_BROWSING_WHITELIST", "SAFE_BROWSING_ALLOWLIST", (byte) 5);
        new C0516nw("SAFE_BROWSING_ALLOWLIST", "SAFE_BROWSING_WHITELIST", (byte) 5);
        new C0516nw("SAFE_BROWSING_ALLOWLIST", "SAFE_BROWSING_ALLOWLIST", (byte) 5);
        new C0516nw("SAFE_BROWSING_PRIVACY_POLICY_URL", "SAFE_BROWSING_PRIVACY_POLICY_URL", (byte) 5);
        new C0516nw("SERVICE_WORKER_BASIC_USAGE", "SERVICE_WORKER_BASIC_USAGE", (byte) 1);
        new C0516nw("SERVICE_WORKER_CACHE_MODE", "SERVICE_WORKER_CACHE_MODE", (byte) 1);
        new C0516nw("SERVICE_WORKER_CONTENT_ACCESS", "SERVICE_WORKER_CONTENT_ACCESS", (byte) 1);
        new C0516nw("SERVICE_WORKER_FILE_ACCESS", "SERVICE_WORKER_FILE_ACCESS", (byte) 1);
        new C0516nw("SERVICE_WORKER_BLOCK_NETWORK_LOADS", "SERVICE_WORKER_BLOCK_NETWORK_LOADS", (byte) 1);
        new C0516nw("SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST", "SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST", (byte) 1);
        new C0516nw("RECEIVE_WEB_RESOURCE_ERROR", "RECEIVE_WEB_RESOURCE_ERROR", (byte) 0);
        new C0516nw("RECEIVE_HTTP_ERROR", "RECEIVE_HTTP_ERROR", (byte) 0);
        new C0516nw("SHOULD_OVERRIDE_WITH_REDIRECTS", "SHOULD_OVERRIDE_WITH_REDIRECTS", (byte) 1);
        new C0516nw("SAFE_BROWSING_HIT", "SAFE_BROWSING_HIT", (byte) 5);
        new C0516nw("WEB_RESOURCE_REQUEST_IS_REDIRECT", "WEB_RESOURCE_REQUEST_IS_REDIRECT", (byte) 1);
        new C0516nw("WEB_RESOURCE_ERROR_GET_DESCRIPTION", "WEB_RESOURCE_ERROR_GET_DESCRIPTION", (byte) 0);
        new C0516nw("WEB_RESOURCE_ERROR_GET_CODE", "WEB_RESOURCE_ERROR_GET_CODE", (byte) 0);
        new C0516nw("SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY", "SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY", (byte) 5);
        new C0516nw("SAFE_BROWSING_RESPONSE_PROCEED", "SAFE_BROWSING_RESPONSE_PROCEED", (byte) 5);
        new C0516nw("SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL", "SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL", (byte) 5);
        new C0516nw("WEB_MESSAGE_PORT_POST_MESSAGE", "WEB_MESSAGE_PORT_POST_MESSAGE", (byte) 0);
        new C0516nw("WEB_MESSAGE_PORT_CLOSE", "WEB_MESSAGE_PORT_CLOSE", (byte) 0);
        f32521a = new C0516nw("WEB_MESSAGE_ARRAY_BUFFER", "WEB_MESSAGE_ARRAY_BUFFER", (byte) 2);
        new C0516nw("WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK", "WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK", (byte) 0);
        new C0516nw("CREATE_WEB_MESSAGE_CHANNEL", "CREATE_WEB_MESSAGE_CHANNEL", (byte) 0);
        new C0516nw("POST_WEB_MESSAGE", "POST_WEB_MESSAGE", (byte) 0);
        new C0516nw("WEB_MESSAGE_CALLBACK_ON_MESSAGE", "WEB_MESSAGE_CALLBACK_ON_MESSAGE", (byte) 0);
        new C0516nw("GET_WEB_VIEW_CLIENT", "GET_WEB_VIEW_CLIENT", (byte) 4);
        new C0516nw("GET_WEB_CHROME_CLIENT", "GET_WEB_CHROME_CLIENT", (byte) 4);
        new C0516nw("GET_WEB_VIEW_RENDERER", "GET_WEB_VIEW_RENDERER", (byte) 7);
        new C0516nw("WEB_VIEW_RENDERER_TERMINATE", "WEB_VIEW_RENDERER_TERMINATE", (byte) 7);
        new C0516nw("TRACING_CONTROLLER_BASIC_USAGE", "TRACING_CONTROLLER_BASIC_USAGE", (byte) 6);
        new hg8();
        new hg8();
        new hg8();
        new C0516nw("WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE", "WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE", (byte) 7);
        f32522b = new ql9();
        new C0516nw("PROXY_OVERRIDE", "PROXY_OVERRIDE:3", (byte) 2);
        f32523c = new C0516nw("MULTI_PROCESS", "MULTI_PROCESS_QUERY", (byte) 2);
        f32524d = new C0516nw("FORCE_DARK", "FORCE_DARK", (byte) 7);
        new C0516nw("FORCE_DARK_STRATEGY", "FORCE_DARK_BEHAVIOR", (byte) 2);
        f32525e = new C0516nw("WEB_MESSAGE_LISTENER", "WEB_MESSAGE_LISTENER", (byte) 2);
        f32526f = new C0516nw("DOCUMENT_START_SCRIPT", "DOCUMENT_START_SCRIPT:1", (byte) 2);
        new C0516nw("PROXY_OVERRIDE_REVERSE_BYPASS", "PROXY_OVERRIDE_REVERSE_BYPASS", (byte) 2);
        new C0516nw("GET_VARIATIONS_HEADER", "GET_VARIATIONS_HEADER", (byte) 2);
        new C0516nw("ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY", "ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY", (byte) 2);
        new C0516nw("GET_COOKIE_INFO", "GET_COOKIE_INFO", (byte) 2);
        new C0516nw("REQUESTED_WITH_HEADER_ALLOW_LIST", "REQUESTED_WITH_HEADER_ALLOW_LIST", (byte) 2);
        new C0516nw("USER_AGENT_METADATA", "USER_AGENT_METADATA", (byte) 2);
        new rl9("USER_AGENT_METADATA_FORM_FACTORS", "USER_AGENT_METADATA", (byte) 0);
        f32527g = new rl9("MULTI_PROFILE", "MULTI_PROFILE", (byte) 1);
        new C0516nw("ATTRIBUTION_REGISTRATION_BEHAVIOR", "ATTRIBUTION_BEHAVIOR", (byte) 2);
        new C0516nw("WEBVIEW_MEDIA_INTEGRITY_API_STATUS", "WEBVIEW_INTEGRITY_API_STATUS", (byte) 2);
        new C0516nw("MUTE_AUDIO", "MUTE_AUDIO", (byte) 2);
        new C0516nw("WEB_AUTHENTICATION", "WEB_AUTHENTICATION", (byte) 2);
        new C0516nw("SPECULATIVE_LOADING_STATUS", "SPECULATIVE_LOADING", (byte) 2);
        new C0516nw("BACK_FORWARD_CACHE", "BACK_FORWARD_CACHE", (byte) 2);
        new C0516nw("BACK_FORWARD_CACHE_SETTINGS", "BACK_FORWARD_CACHE_SETTINGS", (byte) 2);
        new C0516nw("BACK_FORWARD_CACHE_SETTINGS_EXPERIMENTAL_V3", "BACK_FORWARD_CACHE_SETTINGS_V3", (byte) 2);
        new C0516nw("BACK_FORWARD_CACHE_SETTINGS_EXPERIMENTAL_V4", "BACK_FORWARD_CACHE_SETTINGS_V4", (byte) 2);
        new C0516nw("DELETE_BROWSING_DATA", "WEB_STORAGE_DELETE_BROWSING_DATA", (byte) 2);
        new rl9("PREFETCH_URL_V5", "PREFETCH_URL_V5", (byte) 2);
        new C0516nw("ASYNC_WEBVIEW_STARTUP_V2");
        new C0516nw("ASYNC_WEBVIEW_STARTUP");
        new C0516nw("ASYNC_WEBVIEW_STARTUP_ASYNC_STARTUP_LOCATIONS");
        new C0516nw("DEFAULT_TRAFFICSTATS_TAGGING", "DEFAULT_TRAFFICSTATS_TAGGING", (byte) 2);
        new C0516nw("PRERENDER_URL_V2", "PRERENDER_URL_V3", (byte) 2);
        new C0516nw("SPECULATIVE_LOADING_CONFIG_V2", "SPECULATIVE_LOADING_CONFIG_V2", (byte) 2);
        new C0516nw("PREFETCH_CACHE_V1", "PREFETCH_CACHE_V1", (byte) 2);
        new C0516nw("SET_MAX_PRERENDERS_V1", "SET_MAX_PRERENDERS_V1", (byte) 2);
        new C0516nw("SAVE_STATE", "SAVE_STATE", (byte) 2);
        new C0516nw("NAVIGATION_GET_WEB_RESOURCE_ERROR", "NAVIGATION_GET_WEB_RESOURCE_ERROR", (byte) 2);
        new C0516nw("NAVIGATION_LISTENER", "PAGE_GET_URL", (byte) 2);
        f32528h = new C0516nw("PROVIDER_WEAKLY_REF_WEBVIEW", "PROVIDER_WEAKLY_REF_WEBVIEW", (byte) 2);
        new C0516nw("PAYMENT_REQUEST", "PAYMENT_REQUEST", (byte) 2);
        new C0516nw("WEBVIEW_BUILDER_EXPERIMENTAL_V1", "WEBVIEW_BUILDER_V1", (byte) 2);
        new C0516nw("WEBVIEW_BUILDER_EXPERIMENTAL_V2", "WEBVIEW_BUILDER_V2", (byte) 2);
        new C0516nw("COOKIE_INTERCEPT", "COOKIE_INTERCEPT", (byte) 2);
        new C0516nw("WARM_UP_RENDERER_PROCESS", "WARM_UP_RENDERER_PROCESS", (byte) 2);
        new C0516nw("ORIGIN_MATCHED_HEADERS", "EXTRA_HEADER_FOR_ORIGINS", (byte) 2);
        new C0516nw("CUSTOM_REQUEST_HEADERS", "CUSTOM_REQUEST_HEADERS", (byte) 2);
        new hg8();
        new hg8();
        new hg8();
        new C0516nw("PRECONNECT", "PRECONNECT", (byte) 2);
        new C0516nw("ADD_QUIC_HINTS", "ADD_QUIC_HINTS_V1", (byte) 2);
        new C0516nw("HYPERLINK_CONTEXT_MENU_ITEMS", "HYPERLINK_CONTEXT_MENU_ITEMS", (byte) 2);
        new C0516nw("JS_INJECTION_IN_FRAME_AND_WORLD", "JS_INJECTION_IN_FRAME_AND_WORLD", (byte) 2);
    }

    /* JADX INFO: renamed from: a */
    public static UnsupportedOperationException m9894a() {
        return new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
    }

    /* JADX INFO: renamed from: b */
    public static boolean m9895b(String str) {
        Set<AbstractC0553ow> setUnmodifiableSet = Collections.unmodifiableSet(AbstractC0553ow.f26367c);
        HashSet<AbstractC0553ow> hashSet = new HashSet();
        for (AbstractC0553ow abstractC0553ow : setUnmodifiableSet) {
            if (abstractC0553ow.f26368a.equals(str)) {
                hashSet.add(abstractC0553ow);
            }
        }
        if (hashSet.isEmpty()) {
            throw new RuntimeException("Unknown feature ".concat(str));
        }
        for (AbstractC0553ow abstractC0553ow2 : hashSet) {
            if (abstractC0553ow2.mo7768a() || abstractC0553ow2.mo8199b()) {
                return true;
            }
        }
        return false;
    }
}
