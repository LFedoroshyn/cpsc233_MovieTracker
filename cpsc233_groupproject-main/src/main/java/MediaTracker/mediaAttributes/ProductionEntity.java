package MediaTracker.mediaAttributes;

import MediaTracker.media.Media;


import java.util.ArrayList;

public abstract class ProductionEntity implements Comparable<ProductionEntity>{
    /**
     * entities name; Ex. Disney, Sony, Steven Spielberg
     */
    protected final String name;

    protected ArrayList<Media> medias;

    /**
     * Constructor of productionEntity class
     * @param name entities name
     */
    protected ProductionEntity(String name) {
        this.name = name;
        this.medias = new ArrayList<Media>();
    }
    /**
     * Constructor of production Entity class
     * @param name entities name
     * @param medias ArrayList of medias made by the production entity
     */
    protected ProductionEntity(String name, ArrayList<Media> medias) {
        this.name = name;
        this.medias = medias;

    }

    /**
     * get name of entity
     * @return name of entity
     */
    public String getName() {
        return name;
    }

    /**
     * get medias made by entity
     * @return medias made by entity
     */
    public ArrayList<Media> getMedias() {
        return medias;
    }

    /**
     * add media under entity
     * @param media media made by entity
     */
    public void addMedia(Media media) {
        medias.add(media);
    }

    /**
     * get number of medias they have worked on/made/produced
     * @return number of medias made
     */
    public int getNumberOfMedias() {
        return medias.size();
    }

    @Override
    public int compareTo(ProductionEntity otherPE) {
        return this.name.compareTo(otherPE.name);
    }

}
