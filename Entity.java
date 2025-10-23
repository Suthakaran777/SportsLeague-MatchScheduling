package java158;

import java.util.Objects;

public abstract class Entity {
    protected String id;
    
    public Entity(String id) {
        this.id = id;
    }
    
    public String getId() { return id; }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Entity entity = (Entity) obj;
        return Objects.equals(id, entity.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
