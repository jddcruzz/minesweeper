package model;

public class Tile {

    // STATIC 
    public static final String ASCII_TEMPLATE = "[ ]";

    // ATTRIBUTES
    protected boolean flagged = false;
    protected boolean containsTrap = false;
    protected boolean visible = false;
    protected int nearbyTraps = 0;

    // CONSTRUCTOR
    public Tile() {
    }

    // METHODS

    // SET
    public void setNearbyTraps(int value) {
        this.nearbyTraps = value;
    }

    public void setFlag(boolean state) {
        this.flagged = state;
    }

    public void setTrap(boolean state) {
        this.containsTrap = state;
    }

    public void setVisibility(boolean state) {
        this.visible = state;
    }

    // GET
    public int getNearbyTraps() {
        return this.nearbyTraps;
    }

    public boolean trapState() {
        return this.containsTrap;
    }

    public boolean isFlagged() {
        return this.flagged;
    }

    public boolean isVisible() {
        return this.visible;
    }

    public String getASCII() {

        String tileASCII = Tile.ASCII_TEMPLATE;

        // Applies the modifications to the text
        int trapCount = this.nearbyTraps;

        if (this.visible) {

            if (this.containsTrap) {
                tileASCII = "[*]";
            } else {
                tileASCII = String.format("[%d]", trapCount);
            }

        } else if (this.flagged) {
            tileASCII = "[F]";
        }

        return tileASCII;
    }

}
