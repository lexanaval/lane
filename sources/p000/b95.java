package p000;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class b95 implements Menu {

    /* JADX INFO: renamed from: u */
    public static final int[] f2316u = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a */
    public final Context f2317a;

    /* JADX INFO: renamed from: b */
    public final Resources f2318b;

    /* JADX INFO: renamed from: c */
    public boolean f2319c;

    /* JADX INFO: renamed from: d */
    public final boolean f2320d;

    /* JADX INFO: renamed from: e */
    public rg2 f2321e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f2322f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f2323g;

    /* JADX INFO: renamed from: h */
    public boolean f2324h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f2325i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f2326j;

    /* JADX INFO: renamed from: k */
    public boolean f2327k;

    /* JADX INFO: renamed from: l */
    public CharSequence f2328l;

    /* JADX INFO: renamed from: s */
    public d95 f2335s;

    /* JADX INFO: renamed from: m */
    public boolean f2329m = false;

    /* JADX INFO: renamed from: n */
    public boolean f2330n = false;

    /* JADX INFO: renamed from: o */
    public boolean f2331o = false;

    /* JADX INFO: renamed from: p */
    public boolean f2332p = false;

    /* JADX INFO: renamed from: q */
    public final ArrayList f2333q = new ArrayList();

    /* JADX INFO: renamed from: r */
    public final CopyOnWriteArrayList f2334r = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: t */
    public boolean f2336t = false;

    public b95(Context context) {
        boolean zM4196t;
        boolean z = false;
        this.f2317a = context;
        Resources resources = context.getResources();
        this.f2318b = resources;
        this.f2322f = new ArrayList();
        this.f2323g = new ArrayList();
        this.f2324h = true;
        this.f2325i = new ArrayList();
        this.f2326j = new ArrayList();
        this.f2327k = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            if (Build.VERSION.SDK_INT >= 28) {
                zM4196t = gn1.m4196t(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                zM4196t = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (zM4196t) {
                z = true;
            }
        }
        this.f2320d = z;
    }

    /* JADX INFO: renamed from: a */
    public final d95 m975a(int i, int i2, int i3, CharSequence charSequence) {
        int i4;
        int i5 = ((-65536) & i3) >> 16;
        if (i5 < 0 || i5 >= 6) {
            fr2.m3618q("order does not contain a valid category.");
            return null;
        }
        int i6 = (f2316u[i5] << 16) | (65535 & i3);
        d95 d95Var = new d95(this, i, i2, i3, i6, charSequence);
        ArrayList arrayList = this.f2322f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((d95) arrayList.get(size)).f5715d <= i6) {
                i4 = size + 1;
                arrayList.add(i4, d95Var);
                m989o(true);
                return d95Var;
            }
        }
        i4 = 0;
        arrayList.add(i4, d95Var);
        m989o(true);
        return d95Var;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i) {
        return m975a(0, 0, 0, this.f2318b.getString(i));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        int i5;
        PackageManager packageManager = this.f2317a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i4 & 1) == 0) {
            removeGroup(i);
        }
        for (int i6 = 0; i6 < size; i6++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i6);
            int i7 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i7 < 0 ? intent : intentArr[i7]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            d95 d95VarM975a = m975a(i, i2, i3, resolveInfo.loadLabel(packageManager));
            d95VarM975a.setIcon(resolveInfo.loadIcon(packageManager));
            d95VarM975a.f5718g = intent2;
            if (menuItemArr != null && (i5 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i5] = d95VarM975a;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        d95 d95VarM975a = m975a(i, i2, i3, charSequence);
        qm8 qm8Var = new qm8(this.f2317a, this, d95VarM975a);
        d95VarM975a.f5726o = qm8Var;
        qm8Var.setHeaderTitle(d95VarM975a.f5716e);
        return qm8Var;
    }

    /* JADX INFO: renamed from: b */
    public final void m976b(q95 q95Var, Context context) {
        this.f2334r.add(new WeakReference(q95Var));
        q95Var.mo19k(context, this);
        this.f2327k = true;
    }

    /* JADX INFO: renamed from: c */
    public final void m977c(boolean z) {
        if (this.f2332p) {
            return;
        }
        this.f2332p = true;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f2334r;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            q95 q95Var = (q95) weakReference.get();
            if (q95Var == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                q95Var.mo15c(this, z);
            }
        }
        this.f2332p = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        d95 d95Var = this.f2335s;
        if (d95Var != null) {
            mo978d(d95Var);
        }
        this.f2322f.clear();
        m989o(true);
    }

    public final void clearHeader() {
        this.f2328l = null;
        m989o(false);
    }

    @Override // android.view.Menu
    public final void close() {
        m977c(true);
    }

    /* JADX INFO: renamed from: d */
    public boolean mo978d(d95 d95Var) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f2334r;
        boolean zMo16f = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f2335s == d95Var) {
            m993s();
            for (WeakReference weakReference : copyOnWriteArrayList) {
                q95 q95Var = (q95) weakReference.get();
                if (q95Var != null) {
                    zMo16f = q95Var.mo16f(d95Var);
                    if (zMo16f) {
                        break;
                    }
                } else {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            m992r();
            if (zMo16f) {
                this.f2335s = null;
            }
        }
        return zMo16f;
    }

    /* JADX INFO: renamed from: e */
    public boolean mo979e(b95 b95Var, MenuItem menuItem) {
        InterfaceC0674s4 interfaceC0674s4;
        rg2 rg2Var = this.f2321e;
        if (rg2Var == null || (interfaceC0674s4 = ((ActionMenuView) rg2Var.f30433j).f1238G) == null) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((rg2) interfaceC0674s4).f30433j).f1270O.f15463k).iterator();
        while (it.hasNext()) {
            if (((p23) it.next()).f26677a.m11305p()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean mo980f(d95 d95Var) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f2334r;
        boolean zMo17h = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        m993s();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            q95 q95Var = (q95) weakReference.get();
            if (q95Var != null) {
                zMo17h = q95Var.mo17h(d95Var);
                if (zMo17h) {
                    break;
                }
            } else {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        m992r();
        if (zMo17h) {
            this.f2335s = d95Var;
        }
        return zMo17h;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i) {
        MenuItem menuItemFindItem;
        ArrayList arrayList = this.f2322f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            d95 d95Var = (d95) arrayList.get(i2);
            if (d95Var.f5712a == i) {
                return d95Var;
            }
            if (d95Var.hasSubMenu() && (menuItemFindItem = d95Var.f5726o.findItem(i)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final d95 m981g(int i, KeyEvent keyEvent) {
        ArrayList arrayList = this.f2333q;
        arrayList.clear();
        m982h(arrayList, i, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (d95) arrayList.get(0);
        }
        boolean zMo987m = mo987m();
        for (int i2 = 0; i2 < size; i2++) {
            d95 d95Var = (d95) arrayList.get(i2);
            char c = zMo987m ? d95Var.f5721j : d95Var.f5719h;
            char[] cArr = keyData.meta;
            if ((c == cArr[0] && (metaState & 2) == 0) || ((c == cArr[2] && (metaState & 2) != 0) || (zMo987m && c == '\b' && i == 67))) {
                return d95Var;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i) {
        return (MenuItem) this.f2322f.get(i);
    }

    /* JADX INFO: renamed from: h */
    public final void m982h(ArrayList arrayList, int i, KeyEvent keyEvent) {
        char c;
        int i2;
        boolean zMo987m = mo987m();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            ArrayList arrayList2 = this.f2322f;
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                d95 d95Var = (d95) arrayList2.get(i3);
                if (d95Var.hasSubMenu()) {
                    d95Var.f5726o.m982h(arrayList, i, keyEvent);
                }
                if (zMo987m) {
                    c = d95Var.f5721j;
                    i2 = d95Var.f5722k;
                } else {
                    c = d95Var.f5719h;
                    i2 = d95Var.f5720i;
                }
                if ((modifiers & 69647) == (i2 & 69647) && c != 0) {
                    char[] cArr = keyData.meta;
                    if ((c == cArr[0] || c == cArr[2] || (zMo987m && c == '\b' && i == 67)) && d95Var.isEnabled()) {
                        arrayList.add(d95Var);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        ArrayList arrayList = this.f2322f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((d95) arrayList.get(i)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final void m983i() {
        ArrayList arrayListM985k = m985k();
        if (this.f2327k) {
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f2334r;
            boolean zMo14b = false;
            for (WeakReference weakReference : copyOnWriteArrayList) {
                q95 q95Var = (q95) weakReference.get();
                if (q95Var == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zMo14b |= q95Var.mo14b();
                }
            }
            ArrayList arrayList = this.f2325i;
            ArrayList arrayList2 = this.f2326j;
            if (zMo14b) {
                arrayList.clear();
                arrayList2.clear();
                int size = arrayListM985k.size();
                for (int i = 0; i < size; i++) {
                    d95 d95Var = (d95) arrayListM985k.get(i);
                    if ((d95Var.f5735x & 32) == 32) {
                        arrayList.add(d95Var);
                    } else {
                        arrayList2.add(d95Var);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(m985k());
            }
            this.f2327k = false;
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return m981g(i, keyEvent) != null;
    }

    /* JADX INFO: renamed from: k */
    public final ArrayList m985k() {
        boolean z = this.f2324h;
        ArrayList arrayList = this.f2323g;
        if (!z) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f2322f;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            d95 d95Var = (d95) arrayList2.get(i);
            if (d95Var.isVisible()) {
                arrayList.add(d95Var);
            }
        }
        this.f2324h = false;
        this.f2327k = true;
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    public boolean mo986l() {
        return this.f2336t;
    }

    /* JADX INFO: renamed from: m */
    public boolean mo987m() {
        return this.f2319c;
    }

    /* JADX INFO: renamed from: n */
    public boolean mo988n() {
        return this.f2320d;
    }

    /* JADX INFO: renamed from: o */
    public final void m989o(boolean z) {
        if (this.f2329m) {
            this.f2330n = true;
            if (z) {
                this.f2331o = true;
                return;
            }
            return;
        }
        if (z) {
            this.f2324h = true;
            this.f2327k = true;
        }
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f2334r;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        m993s();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            q95 q95Var = (q95) weakReference.get();
            if (q95Var == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                q95Var.mo18i();
            }
        }
        m992r();
    }

    /* JADX INFO: renamed from: p */
    public final boolean m990p(MenuItem menuItem, g95 g95Var, int i) {
        boolean zExpandActionView;
        d95 d95Var = (d95) menuItem;
        boolean zMo13a = false;
        if (d95Var == null || !d95Var.isEnabled()) {
            return false;
        }
        b95 b95Var = d95Var.f5725n;
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = d95Var.f5727p;
        if ((onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(d95Var)) && !b95Var.mo979e(b95Var, d95Var)) {
            Intent intent = d95Var.f5718g;
            if (intent != null) {
                try {
                    b95Var.f2317a.startActivity(intent);
                    zExpandActionView = true;
                } catch (ActivityNotFoundException e) {
                    Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e);
                    zExpandActionView = false;
                }
            }
            zExpandActionView = false;
        } else {
            zExpandActionView = true;
        }
        if ((d95Var.f5736y & 8) != 0 && d95Var.f5737z != null) {
            zExpandActionView |= d95Var.expandActionView();
            if (zExpandActionView) {
                m977c(true);
            }
        } else if (d95Var.hasSubMenu()) {
            if ((i & 4) == 0) {
                m977c(false);
            }
            if (!d95Var.hasSubMenu()) {
                qm8 qm8Var = new qm8(this.f2317a, this, d95Var);
                d95Var.f5726o = qm8Var;
                qm8Var.setHeaderTitle(d95Var.f5716e);
            }
            qm8 qm8Var2 = d95Var.f5726o;
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f2334r;
            if (!copyOnWriteArrayList.isEmpty()) {
                zMo13a = g95Var != null ? g95Var.mo13a(qm8Var2) : false;
                for (WeakReference weakReference : copyOnWriteArrayList) {
                    q95 q95Var = (q95) weakReference.get();
                    if (q95Var == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else if (!zMo13a) {
                        zMo13a = q95Var.mo13a(qm8Var2);
                    }
                }
            }
            zExpandActionView |= zMo13a;
            if (!zExpandActionView) {
                m977c(true);
            }
        } else if ((i & 1) == 0) {
            m977c(true);
        }
        return zExpandActionView;
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i, int i2) {
        return m990p(findItem(i), null, i2);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        d95 d95VarM981g = m981g(i, keyEvent);
        boolean zM990p = d95VarM981g != null ? m990p(d95VarM981g, null, i2) : false;
        if ((i2 & 2) != 0) {
            m977c(true);
        }
        return zM990p;
    }

    /* JADX INFO: renamed from: q */
    public final void m991q(int i, CharSequence charSequence, int i2, View view) {
        if (view != null) {
            this.f2328l = null;
        } else {
            if (i > 0) {
                this.f2328l = this.f2318b.getText(i);
            } else if (charSequence != null) {
                this.f2328l = charSequence;
            }
            if (i2 > 0) {
                this.f2317a.getDrawable(i2);
            }
        }
        m989o(false);
    }

    /* JADX INFO: renamed from: r */
    public final void m992r() {
        this.f2329m = false;
        if (this.f2330n) {
            this.f2330n = false;
            m989o(this.f2331o);
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i) {
        ArrayList arrayList = this.f2322f;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (((d95) arrayList.get(i3)).f5713b == i) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 >= 0) {
            int size2 = arrayList.size() - i3;
            while (true) {
                int i4 = i2 + 1;
                if (i2 >= size2 || ((d95) arrayList.get(i3)).f5713b != i) {
                    break;
                }
                if (i3 >= 0 && i3 < arrayList.size()) {
                    arrayList.remove(i3);
                }
                i2 = i4;
            }
            m989o(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i) {
        ArrayList arrayList = this.f2322f;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (((d95) arrayList.get(i2)).f5712a == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0 || i2 >= arrayList.size()) {
            return;
        }
        arrayList.remove(i2);
        m989o(true);
    }

    /* JADX INFO: renamed from: s */
    public final void m993s() {
        if (this.f2329m) {
            return;
        }
        this.f2329m = true;
        this.f2330n = false;
        this.f2331o = false;
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i, boolean z, boolean z2) {
        ArrayList arrayList = this.f2322f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            d95 d95Var = (d95) arrayList.get(i2);
            if (d95Var.f5713b == i) {
                d95Var.f5735x = (d95Var.f5735x & (-5)) | (z2 ? 4 : 0);
                d95Var.setCheckable(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.f2336t = z;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i, boolean z) {
        ArrayList arrayList = this.f2322f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            d95 d95Var = (d95) arrayList.get(i2);
            if (d95Var.f5713b == i) {
                d95Var.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i, boolean z) {
        ArrayList arrayList = this.f2322f;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            d95 d95Var = (d95) arrayList.get(i2);
            if (d95Var.f5713b == i) {
                int i3 = d95Var.f5735x;
                int i4 = (i3 & (-9)) | (z ? 0 : 8);
                d95Var.f5735x = i4;
                if (i3 != i4) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            m989o(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.f2319c = z;
        m989o(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f2322f.size();
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return m975a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return m975a(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, int i4) {
        return m975a(i, i2, i3, this.f2318b.getString(i4));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.f2318b.getString(i));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.f2318b.getString(i4));
    }

    /* JADX INFO: renamed from: j */
    public b95 mo984j() {
        return this;
    }
}
