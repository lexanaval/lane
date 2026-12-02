package p000;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.skiy.lane.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wj9 {

    /* JADX INFO: renamed from: d */
    public static final ArrayList f38850d = new ArrayList();

    /* JADX INFO: renamed from: a */
    public WeakHashMap f38851a;

    /* JADX INFO: renamed from: b */
    public SparseArray f38852b;

    /* JADX INFO: renamed from: c */
    public WeakReference f38853c;

    /* JADX INFO: renamed from: a */
    public final View m11573a(View view) {
        int size;
        WeakHashMap weakHashMap = this.f38851a;
        if (weakHashMap != null && weakHashMap.containsKey(view)) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View viewM11573a = m11573a(viewGroup.getChildAt(childCount));
                    if (viewM11573a != null) {
                        return viewM11573a;
                    }
                }
            }
            ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
            if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                arrayList.get(size).getClass();
                px7.m8567c();
            }
        }
        return null;
    }
}
