package p000;

import com.skiy.lane.player.PersonalWaveDatabase;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class os7 {

    /* JADX INFO: renamed from: a */
    public final so1 f26180a;

    /* JADX INFO: renamed from: b */
    public final w73 f26181b;

    /* JADX INFO: renamed from: c */
    public final l26 f26182c;

    /* JADX INFO: renamed from: d */
    public final l54 f26183d;

    /* JADX INFO: renamed from: e */
    public final xf5 f26184e;

    public os7(PersonalWaveDatabase personalWaveDatabase) {
        f22 f22Var = p92.f26968a;
        ls7 ls7Var = new ls7((byte) 0);
        f22Var.getClass();
        this.f26180a = f22Var;
        this.f26181b = ls7Var;
        this.f26182c = personalWaveDatabase.mo1989l();
        this.f26183d = yb4.m12578h(new oa7((byte) 25));
        this.f26184e = new xf5();
    }

    /* JADX INFO: renamed from: a */
    public final Object m8131a(String str, String str2, String str3, ti7 ti7Var, zo8 zo8Var) {
        return e65.m2782O(this.f26180a, new mt0(this, str, str2, str3, ti7Var, null), zo8Var);
    }

    /* JADX INFO: renamed from: b */
    public final Object m8132b(String str, String str2, zo8 zo8Var) {
        Object objM2782O = e65.m2782O(this.f26180a, new cd0((Object) this, (Object) str, (Object) str2, (nn1) null, (byte) 6), zo8Var);
        return objM2782O == ap1.f1423i ? objM2782O : dc9.f5870a;
    }

    /* JADX INFO: renamed from: c */
    public final Object m8133c(String str, r26 r26Var, zo8 zo8Var) {
        Object objM2782O = e65.m2782O(this.f26180a, new cd0((Object) str, (Object) r26Var, (Object) this, (nn1) null, (byte) 7), zo8Var);
        return objM2782O == ap1.f1423i ? objM2782O : dc9.f5870a;
    }
}
