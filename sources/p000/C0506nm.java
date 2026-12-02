package p000;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import com.skiy.lane.internal.C0103N;

/* JADX INFO: renamed from: nm */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0506nm implements AudioManager.OnAudioFocusChangeListener {

    /* JADX INFO: renamed from: a */
    public final AudioFocusRequest f24043a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0543om f24044b;

    public C0506nm(C0543om c0543om) {
        this.f24044b = c0543om;
        AudioFocusRequest audioFocusRequestBuild = new AudioFocusRequest.Builder(c0543om.f25859c ? 2 : 1).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build()).setAcceptsDelayedFocusGain(false).setWillPauseWhenDucked(true).setOnAudioFocusChangeListener(this, c0543om.f25862f).build();
        audioFocusRequestBuild.getClass();
        this.f24043a = audioFocusRequestBuild;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        int i2;
        C0543om c0543om = this.f24044b;
        synchronized (c0543om.f25863g) {
            if (!c0543om.f25867k && c0543om.f25864h == this) {
                C0433ln c0433ln = c0543om.f25858b;
                final boolean z = true;
                if (c0433ln != null) {
                    if (i == -3) {
                        i2 = 223;
                    } else if (i == -2) {
                        i2 = 222;
                    } else if (i == -1) {
                        i2 = 221;
                    } else if (i == 1) {
                        i2 = 220;
                    }
                    C0396kn c0396kn = (C0396kn) c0433ln.f20072d.getValue();
                    if (c0396kn != null && c0433ln.f20070b.m1609h(c0396kn.f18288c)) {
                        c0433ln.m6921a(c0396kn, i2, null, 1);
                    }
                }
                if (i != -3) {
                    final boolean z2 = false;
                    if (i == -2) {
                        final wh5 wh5Var = c0543om.f25857a;
                        if (!((Boolean) wh5Var.f38753l.getValue()).booleanValue()) {
                            wh5Var.f38764w.mo3253d(new w73() { // from class: nh5
                                @Override // p000.w73
                                /* JADX INFO: renamed from: b */
                                public final Object mo240b() {
                                    wh5 wh5Var2 = wh5Var;
                                    mg8 mg8Var = wh5Var2.f38763v;
                                    rh5 rh5Var = rh5.f30496j;
                                    boolean z3 = z;
                                    dc9 dc9Var = dc9.f5870a;
                                    if (z3) {
                                        if (mg8Var.getValue() != rh5Var) {
                                            mg8Var.getClass();
                                            mg8Var.m7181m(null, rh5Var);
                                            C0103N.f4874a.b16(wh5Var2.m11518c());
                                            return dc9Var;
                                        }
                                    } else {
                                        if (!z || !((Boolean) wh5Var2.f38752k.getValue()).booleanValue() || !((Boolean) wh5Var2.f38756o.getValue()).booleanValue()) {
                                            mg8Var.getClass();
                                            mg8Var.m7181m(null, rh5.f30495i);
                                            return dc9Var;
                                        }
                                        if (mg8Var.getValue() == rh5Var) {
                                            C0103N.f4874a.b04(wh5Var2.m11518c(), 7, 0L, 0L, "");
                                            mg8Var.m7181m(null, rh5.f30497k);
                                            return dc9Var;
                                        }
                                    }
                                    return dc9Var;
                                }
                            });
                        }
                        c0543om.m8090e(false);
                    } else if (i == -1) {
                        C0506nm c0506nm = c0543om.f25864h;
                        if (c0506nm != null) {
                            c0543om.f25864h = null;
                            c0543om.f25861e.abandonAudioFocusRequest(c0506nm.f24043a);
                        }
                        c0543om.f25857a.f38732A.mo240b();
                        final wh5 wh5Var2 = c0543om.f25857a;
                        if (!((Boolean) wh5Var2.f38753l.getValue()).booleanValue()) {
                            wh5Var2.f38764w.mo3253d(new w73() { // from class: nh5
                                @Override // p000.w73
                                /* JADX INFO: renamed from: b */
                                public final Object mo240b() {
                                    wh5 wh5Var3 = wh5Var2;
                                    mg8 mg8Var = wh5Var3.f38763v;
                                    rh5 rh5Var = rh5.f30496j;
                                    boolean z3 = z2;
                                    dc9 dc9Var = dc9.f5870a;
                                    if (z3) {
                                        if (mg8Var.getValue() != rh5Var) {
                                            mg8Var.getClass();
                                            mg8Var.m7181m(null, rh5Var);
                                            C0103N.f4874a.b16(wh5Var3.m11518c());
                                            return dc9Var;
                                        }
                                    } else {
                                        if (!z2 || !((Boolean) wh5Var3.f38752k.getValue()).booleanValue() || !((Boolean) wh5Var3.f38756o.getValue()).booleanValue()) {
                                            mg8Var.getClass();
                                            mg8Var.m7181m(null, rh5.f30495i);
                                            return dc9Var;
                                        }
                                        if (mg8Var.getValue() == rh5Var) {
                                            C0103N.f4874a.b04(wh5Var3.m11518c(), 7, 0L, 0L, "");
                                            mg8Var.m7181m(null, rh5.f30497k);
                                            return dc9Var;
                                        }
                                    }
                                    return dc9Var;
                                }
                            });
                        }
                        c0543om.m8090e(false);
                    } else if (i == 1) {
                        c0543om.m8090e(false);
                        final wh5 wh5Var3 = c0543om.f25857a;
                        if (!((Boolean) wh5Var3.f38753l.getValue()).booleanValue()) {
                            wh5Var3.f38764w.mo3253d(new w73() { // from class: nh5
                                @Override // p000.w73
                                /* JADX INFO: renamed from: b */
                                public final Object mo240b() {
                                    wh5 wh5Var4 = wh5Var3;
                                    mg8 mg8Var = wh5Var4.f38763v;
                                    rh5 rh5Var = rh5.f30496j;
                                    boolean z3 = z2;
                                    dc9 dc9Var = dc9.f5870a;
                                    if (z3) {
                                        if (mg8Var.getValue() != rh5Var) {
                                            mg8Var.getClass();
                                            mg8Var.m7181m(null, rh5Var);
                                            C0103N.f4874a.b16(wh5Var4.m11518c());
                                            return dc9Var;
                                        }
                                    } else {
                                        if (!z || !((Boolean) wh5Var4.f38752k.getValue()).booleanValue() || !((Boolean) wh5Var4.f38756o.getValue()).booleanValue()) {
                                            mg8Var.getClass();
                                            mg8Var.m7181m(null, rh5.f30495i);
                                            return dc9Var;
                                        }
                                        if (mg8Var.getValue() == rh5Var) {
                                            C0103N.f4874a.b04(wh5Var4.m11518c(), 7, 0L, 0L, "");
                                            mg8Var.m7181m(null, rh5.f30497k);
                                            return dc9Var;
                                        }
                                    }
                                    return dc9Var;
                                }
                            });
                        }
                    }
                } else {
                    c0543om.m8090e(true);
                }
            }
        }
    }
}
