package fr.iutlens.odefrance.model;

/**
 * The enum Categorie.
 */
public enum Categorie {
    /**
     * The Eau plate.
     */
    EAU_PLATE("eau plate"),
    /**
     * The Eau gazeuse.
     */
    EAU_GAZEUSE("eau gazeuse");
    private final String cat;

    Categorie(String cat) {
        this.cat = cat;
    }

    @Override
    public String toString() {
        return cat;
    }



}
