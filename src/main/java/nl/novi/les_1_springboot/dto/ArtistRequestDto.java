package nl.novi.les_1_springboot.dto;

import jakarta.validation.constraints.NotNull;

public class ArtistRequestDto {
    @NotNull
    private String name;

    private String biography;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBiography() {
        return biography;
    }

    public void setBiography(String biography) {
        this.biography = biography;
    }
}
