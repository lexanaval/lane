package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cf0 extends AbstractC0836wi {

    /* JADX INFO: renamed from: a */
    public final Integer f4151a;

    /* JADX INFO: renamed from: b */
    public final String f4152b;

    /* JADX INFO: renamed from: c */
    public final String f4153c;

    /* JADX INFO: renamed from: d */
    public final String f4154d;

    /* JADX INFO: renamed from: e */
    public final String f4155e;

    /* JADX INFO: renamed from: f */
    public final String f4156f;

    /* JADX INFO: renamed from: g */
    public final String f4157g;

    /* JADX INFO: renamed from: h */
    public final String f4158h;

    /* JADX INFO: renamed from: i */
    public final String f4159i;

    /* JADX INFO: renamed from: j */
    public final String f4160j;

    /* JADX INFO: renamed from: k */
    public final String f4161k;

    /* JADX INFO: renamed from: l */
    public final String f4162l;

    public cf0(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.f4151a = num;
        this.f4152b = str;
        this.f4153c = str2;
        this.f4154d = str3;
        this.f4155e = str4;
        this.f4156f = str5;
        this.f4157g = str6;
        this.f4158h = str7;
        this.f4159i = str8;
        this.f4160j = str9;
        this.f4161k = str10;
        this.f4162l = str11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0836wi)) {
            return false;
        }
        AbstractC0836wi abstractC0836wi = (AbstractC0836wi) obj;
        if (!this.f4151a.equals(((cf0) abstractC0836wi).f4151a)) {
            return false;
        }
        if (!this.f4152b.equals(((cf0) abstractC0836wi).f4152b)) {
            return false;
        }
        if (!this.f4153c.equals(((cf0) abstractC0836wi).f4153c)) {
            return false;
        }
        if (!this.f4154d.equals(((cf0) abstractC0836wi).f4154d)) {
            return false;
        }
        if (!this.f4155e.equals(((cf0) abstractC0836wi).f4155e)) {
            return false;
        }
        if (!this.f4156f.equals(((cf0) abstractC0836wi).f4156f)) {
            return false;
        }
        if (!this.f4157g.equals(((cf0) abstractC0836wi).f4157g)) {
            return false;
        }
        if (!this.f4158h.equals(((cf0) abstractC0836wi).f4158h)) {
            return false;
        }
        if (!this.f4159i.equals(((cf0) abstractC0836wi).f4159i)) {
            return false;
        }
        if (!this.f4160j.equals(((cf0) abstractC0836wi).f4160j)) {
            return false;
        }
        if (this.f4161k.equals(((cf0) abstractC0836wi).f4161k)) {
            return this.f4162l.equals(((cf0) abstractC0836wi).f4162l);
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((((((((((((this.f4151a.hashCode() ^ 1000003) * 1000003) ^ this.f4152b.hashCode()) * 1000003) ^ this.f4153c.hashCode()) * 1000003) ^ this.f4154d.hashCode()) * 1000003) ^ this.f4155e.hashCode()) * 1000003) ^ this.f4156f.hashCode()) * 1000003) ^ this.f4157g.hashCode()) * 1000003) ^ this.f4158h.hashCode()) * 1000003) ^ this.f4159i.hashCode()) * 1000003) ^ this.f4160j.hashCode()) * 1000003) ^ this.f4161k.hashCode()) * 1000003) ^ this.f4162l.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AndroidClientInfo{sdkVersion=");
        sb.append(this.f4151a);
        sb.append(", model=");
        sb.append(this.f4152b);
        sb.append(", hardware=");
        sb.append(this.f4153c);
        sb.append(", device=");
        sb.append(this.f4154d);
        sb.append(", product=");
        sb.append(this.f4155e);
        sb.append(", osBuild=");
        sb.append(this.f4156f);
        sb.append(", manufacturer=");
        sb.append(this.f4157g);
        sb.append(", fingerprint=");
        sb.append(this.f4158h);
        sb.append(", locale=");
        sb.append(this.f4159i);
        sb.append(", country=");
        sb.append(this.f4160j);
        sb.append(", mccMnc=");
        sb.append(this.f4161k);
        sb.append(", applicationBuild=");
        return ov6.m8187o(sb, this.f4162l, "}");
    }
}
