package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mj1 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f22303i;

    public /* synthetic */ mj1(byte b) {
        this.f22303i = b;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        switch (this.f22303i) {
            case 0:
                oj1.m8043b("LocalViewConfiguration");
                throw null;
            case 1:
                oj1.m8043b("LocalWindowInfo");
                throw null;
            case 2:
                return new nj1();
            case 3:
                return null;
            case 4:
                oj1.m8043b("LocalAutofillTree");
                throw null;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                oj1.m8043b("LocalAutofillManager");
                throw null;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                oj1.m8043b("LocalClipboardManager");
                throw null;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                oj1.m8043b("LocalClipboard");
                throw null;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                oj1.m8043b("LocalGraphicsContext");
                throw null;
            case 9:
                oj1.m8043b("LocalFontFamilyResolver");
                throw null;
            case 10:
                oj1.m8043b("LocalDensity");
                throw null;
            case 11:
                oj1.m8043b("LocalFocusManager");
                throw null;
            case 12:
                oj1.m8043b("LocalFontLoader");
                throw null;
            case 13:
                oj1.m8043b("LocalHapticFeedback");
                throw null;
            case 14:
                oj1.m8043b("LocalInputManager");
                throw null;
            case 15:
                oj1.m8043b("LocalLayoutDirection");
                throw null;
            case 16:
                oj1.m8043b("LocalProvidableLocaleList");
                throw null;
            case 17:
            case 18:
                return null;
            case 19:
                oj1.m8043b("LocalTextToolbar");
                throw null;
            case 20:
                oj1.m8043b("LocalUriHandler");
                throw null;
            case 21:
                xi1.m12178b("Unexpected call to default provider");
                throw new sf1();
            case 22:
                return new h00(hl8.f12990a, (byte) 0);
            case 23:
                return ov6.m8182j(c04.f3512a);
            case 24:
                return dc9.f5870a;
            case 25:
                return ti7.Companion.serializer();
            case 26:
                return new fz7("kotlinx.datetime.DateTimeUnit.DateBased", fk7.m3566a(ry1.class), new p91[]{fk7.m3566a(ty1.class), fk7.m3566a(vy1.class)}, new a74[]{bz1.f3460a, yb5.f41643a});
            case 27:
                return new fz7("kotlinx.datetime.DateTimeUnit", fk7.m3566a(yy1.class), new p91[]{fk7.m3566a(ty1.class), fk7.m3566a(vy1.class), fk7.m3566a(xy1.class)}, new a74[]{bz1.f3460a, yb5.f41643a, py8.f28137a});
            case 28:
                g48[] g48VarArr = new g48[0];
                if (nl8.m7654p0("kotlinx.datetime.DayBased")) {
                    fr2.m3618q("Blank serial names are prohibited");
                    return null;
                }
                q91 q91Var = new q91("kotlinx.datetime.DayBased");
                v04 v04Var = v04.f36362a;
                q91Var.m8686a("days", v04.f36363b);
                return new i48("kotlinx.datetime.DayBased", wl8.f38939d, q91Var.f28533c.size(), r00.m9104o0(g48VarArr), q91Var);
            default:
                return ov6.m8182j(c04.f3512a);
        }
    }
}
