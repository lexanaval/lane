package p000;

import android.content.Context;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bw2 {

    /* JADX INFO: renamed from: a */
    public final String f3330a;

    /* JADX INFO: renamed from: b */
    public final String f3331b;

    /* JADX INFO: renamed from: c */
    public final String f3332c;

    /* JADX INFO: renamed from: d */
    public final String f3333d;

    /* JADX INFO: renamed from: e */
    public final String f3334e;

    /* JADX INFO: renamed from: f */
    public final String f3335f;

    /* JADX INFO: renamed from: g */
    public final String f3336g;

    /* JADX INFO: renamed from: h */
    public final String f3337h;

    public bw2(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        int i = ml8.f22420a;
        tt4.m10389o("ApplicationId must be set.", !(str == null || str.trim().isEmpty()));
        this.f3331b = str;
        this.f3330a = str2;
        this.f3332c = str3;
        this.f3333d = str4;
        this.f3334e = str5;
        this.f3335f = str6;
        this.f3336g = str7;
        this.f3337h = str8;
    }

    /* JADX INFO: renamed from: a */
    public static bw2 m1359a(Context context) {
        d65 d65Var = new d65(context);
        String strM2260p = d65Var.m2260p("google_app_id");
        if (TextUtils.isEmpty(strM2260p)) {
            return null;
        }
        return new bw2(strM2260p, d65Var.m2260p("google_api_key"), d65Var.m2260p("firebase_database_url"), d65Var.m2260p("ga_trackingId"), d65Var.m2260p("gcm_defaultSenderId"), d65Var.m2260p("google_storage_bucket"), d65Var.m2260p("recaptcha_site_key"), d65Var.m2260p("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bw2)) {
            return false;
        }
        bw2 bw2Var = (bw2) obj;
        return Objects.equals(this.f3331b, bw2Var.f3331b) && Objects.equals(this.f3330a, bw2Var.f3330a) && Objects.equals(this.f3332c, bw2Var.f3332c) && Objects.equals(this.f3333d, bw2Var.f3333d) && Objects.equals(this.f3334e, bw2Var.f3334e) && Objects.equals(this.f3335f, bw2Var.f3335f) && Objects.equals(this.f3336g, bw2Var.f3336g) && Objects.equals(this.f3337h, bw2Var.f3337h);
    }

    public final int hashCode() {
        return Objects.hash(this.f3331b, this.f3330a, this.f3332c, this.f3333d, this.f3334e, this.f3335f, this.f3336g, this.f3337h);
    }

    public final String toString() {
        ep3 ep3Var = new ep3(this);
        ep3Var.m3121k(this.f3331b, "applicationId");
        ep3Var.m3121k(this.f3330a, "apiKey");
        ep3Var.m3121k(this.f3332c, "databaseUrl");
        ep3Var.m3121k(this.f3334e, "gcmSenderId");
        ep3Var.m3121k(this.f3335f, "storageBucket");
        ep3Var.m3121k(this.f3336g, "recaptchaSiteKey");
        ep3Var.m3121k(this.f3337h, "projectId");
        return ep3Var.toString();
    }
}
