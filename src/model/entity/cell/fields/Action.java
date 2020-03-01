package model.entity.cell.fields;

import model.entity.cell.CellStandardImpl;

public interface Action {
    /**
     * 
     * @return a copy of this cell;
     */
    CellStandardImpl makeChild();
    /**
     * call and active the MutationGene.
     */
    void makeMutation();
}
