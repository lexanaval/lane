package p000;

import android.view.MotionEvent;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t28 {

    /* JADX INFO: renamed from: a */
    public static final px7 f33291a = fv7.f10096a0;

    /* JADX INFO: renamed from: a */
    public static final boolean m10052a(ft6 ft6Var) {
        MotionEvent motionEventM3663a;
        List list = ft6Var.f9983a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((nt6) list.get(i)).f24351i != 2) {
                MotionEvent motionEventM3663a2 = ft6Var.m3663a();
                if ((motionEventM3663a2 == null || !motionEventM3663a2.isFromSource(8194)) && ((motionEventM3663a = ft6Var.m3663a()) == null || !motionEventM3663a.isFromSource(1048584))) {
                    return false;
                }
            }
        }
        return true;
    }
}
