package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xx6 {

    /* JADX INFO: renamed from: a */
    public boolean f41025a;

    /* JADX INFO: renamed from: b */
    public boolean f41026b;

    /* JADX INFO: renamed from: c */
    public boolean f41027c;

    /* JADX INFO: renamed from: d */
    public boolean f41028d;

    /* JADX INFO: renamed from: e */
    public boolean f41029e;

    /* JADX INFO: renamed from: f */
    public boolean f41030f;

    /* JADX INFO: renamed from: g */
    public boolean f41031g;

    /* JADX INFO: renamed from: h */
    public int f41032h;

    /* JADX INFO: renamed from: i */
    public String f41033i;

    /* JADX INFO: renamed from: a */
    public final yx6 m12341a() {
        if (!this.f41030f) {
            return null;
        }
        boolean z = this.f41029e;
        boolean z2 = false;
        String str = "{visible:" + (z || this.f41028d) + ",foreground:" + this.f41026b + ",reducedMotion:" + this.f41027c + ",playing:" + (this.f41025a && z) + "}";
        String str2 = str + ":" + this.f41028d + ":" + this.f41029e;
        if (str2.equals(this.f41033i)) {
            return null;
        }
        this.f41033i = str2;
        int i = this.f41032h + 1;
        this.f41032h = i;
        boolean z3 = this.f41029e;
        boolean z4 = this.f41028d;
        StringBuilder sbM7226n = ml1.m7226n(z3 ? 1 : 0, "\n                (function(){\n                  const api=window.LaneWireframe;if(!api)return null;\n                  for(const el of [document.getElementById('lane-canvas'),document.getElementById('lane-poster')]){\n                    if(el)el.style.opacity='", "';\n                  }\n                  const d=api.setHostState(", str, ");\n                  if(d.webglAvailable&&!window.__lanePremiumWarmRequested){\n                    if(");
        sbM7226n.append(z4);
        sbM7226n.append(")api.seekFrame(0);\n                    window.__lanePremiumWarmRequested=true;\n                    requestAnimationFrame(()=>requestAnimationFrame(()=>{window.__lanePremiumFrameReady=true;}));\n                  }\n                  return true;\n                })()\n            ");
        String strM8084J = ol8.m8084J(sbM7226n.toString());
        if (!this.f41026b || (!this.f41029e && !this.f41028d)) {
            z2 = true;
        }
        return new yx6(i, strM8084J, z2);
    }
}
