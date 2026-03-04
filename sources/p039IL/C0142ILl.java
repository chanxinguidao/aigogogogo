package p039IL;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;

/* compiled from: Challenge.java */
/* renamed from: I丨L.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0142ILl {

    /* renamed from: IL1Iii, reason: collision with root package name */
    public final String f3717IL1Iii;

    /* renamed from: ILil, reason: collision with root package name */
    public final Map<String, String> f3718ILil;

    public C0142ILl(String str, Map<String, String> map) {
        Objects.requireNonNull(str, "scheme == null");
        Objects.requireNonNull(map, "authParams == null");
        this.f3717IL1Iii = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey() == null ? null : entry.getKey().toLowerCase(Locale.US), entry.getValue());
        }
        this.f3718ILil = Collections.unmodifiableMap(linkedHashMap);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof C0142ILl) {
            C0142ILl c0142ILl = (C0142ILl) obj;
            if (c0142ILl.f3717IL1Iii.equals(this.f3717IL1Iii) && c0142ILl.f3718ILil.equals(this.f3718ILil)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((899 + this.f3717IL1Iii.hashCode()) * 31) + this.f3718ILil.hashCode();
    }

    public String toString() {
        return this.f3717IL1Iii + " authParams=" + this.f3718ILil;
    }
}
