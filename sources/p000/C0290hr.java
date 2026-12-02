package p000;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: hr */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0290hr implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f13235i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f13236j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f13237k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f13238l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f13239m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f13240n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f13241o;

    public /* synthetic */ C0290hr(Context context, y73 y73Var, i93 i93Var, lv7 lv7Var, int i, View view) {
        this.f13237k = context;
        this.f13238l = y73Var;
        this.f13239m = i93Var;
        this.f13240n = lv7Var;
        this.f13236j = i;
        this.f13241o = view;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f13235i;
        Object obj = this.f13241o;
        Object obj2 = this.f13240n;
        Object obj3 = this.f13239m;
        Object obj4 = this.f13238l;
        Object obj5 = this.f13237k;
        switch (b) {
            case 0:
                View view = (View) obj;
                view.getClass();
                return new ak9((Context) obj5, (y73) obj4, (i93) obj3, (lv7) obj2, this.f13236j, (ViewTreeObserverOnGlobalLayoutListenerC0429lj) view).getLayoutNode();
            default:
                List list = (List) obj5;
                uz4 uz4Var = (uz4) obj4;
                List list2 = (List) obj3;
                String str = (String) obj2;
                rh7 rh7Var = (rh7) obj;
                ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((wa4) it.next()).f38438b);
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj6 = arrayList.get(i);
                    i++;
                    if (!nl8.m7654p0((String) obj6)) {
                        arrayList2.add(obj6);
                    }
                }
                List listM12043W0 = xb1.m12043W0(xb1.m12040T0(xb1.m12044X0(arrayList2)));
                Collections.shuffle(listM12043W0);
                List listM12033M0 = xb1.m12033M0(listM12043W0, 2);
                l86 l86Var = uz4Var.f36312d;
                n96 n96Var = new n96(str);
                if (listM12033M0.isEmpty()) {
                    listM12033M0 = null;
                }
                l86.m6593H(l86Var, list2, this.f13236j, null, n96Var, null, null, rh7Var, listM12033M0 != null ? new b96(listM12033M0, 0, 1, 50) : null, 500);
                return dc9.f5870a;
        }
    }

    public /* synthetic */ C0290hr(List list, uz4 uz4Var, List list2, int i, String str, rh7 rh7Var) {
        this.f13237k = list;
        this.f13238l = uz4Var;
        this.f13239m = list2;
        this.f13236j = i;
        this.f13240n = str;
        this.f13241o = rh7Var;
    }
}
