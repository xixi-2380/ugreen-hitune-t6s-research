package javax.validation;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class ConstraintViolationException extends ValidationException {
    private final Set<Object> constraintViolations;

    public ConstraintViolationException(String str, Set<Object> set) {
        super(str);
        if (set == null) {
            this.constraintViolations = null;
        } else {
            this.constraintViolations = new HashSet(set);
        }
    }

    public Set<Object> getConstraintViolations() {
        return this.constraintViolations;
    }

    public ConstraintViolationException(Set<Object> set) {
        this(null, set);
    }
}
