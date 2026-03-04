package MediaTracker.mediaAttributes;

import MediaTracker.media.Media;
import MediaTracker.media.Movie;

import java.util.ArrayList;

public class Director extends ProductionEntity {
    /**
     * Director class extends production Entity
     * @param name name of director. Ex. Steven Spielberg
     */
    public Director(String name) {
        super(name);

    }
    /**
     * Director class extends production Entity
     * @param name name of director. Ex. Steven Spielberg
     * @param medias list of medias made by director
     */
    public Director(String name, ArrayList<Media> medias) {
        super(name, medias);
    }

    /**
     * Compares two objects for equivalence of name
     * @param object object being compared for equivalence
     * @return true iff the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if(object != null){
            if (getClass() == object.getClass()) {
                Director other = (Director) object;
                if(this.name.equals(other.name)){
                    return true;
                }

            }
        }
        return false;
    }

    @Override
    public String toString() {
        return getName();
    }

}
