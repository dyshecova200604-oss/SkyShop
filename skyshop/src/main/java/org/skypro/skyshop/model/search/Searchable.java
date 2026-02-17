package org.skypro.skyshop.model.search;
import java.util.Collection;
import java.util.UUID;

public interface Searchable {

    String getTitle();
    String getDescription();
    UUID id();

    UUID getId();

    String getSearchTerm();
    String contentType();

    String getContentType();

    String getName();
    default String getStringRepresentation(){
        return getName() + " - " +  contentType();    }

    Collection<Object>  searchTerm();
}
