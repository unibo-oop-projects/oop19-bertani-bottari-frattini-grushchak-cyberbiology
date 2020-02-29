package model.entity.stone;

import model.entity.AbstractEntity;
import model.entity.Entity;
import model.entity.EntityTypeNameEnum;

public class Stone extends AbstractEntity implements Entity {

    private final EntityTypeNameEnum entityTypeName = EntityTypeNameEnum.STONE;
    
    protected Stone(final int x, final int y, final EntityTypeNameEnum entityTypeName) {
        super(x, y, entityTypeName);
    }

}
