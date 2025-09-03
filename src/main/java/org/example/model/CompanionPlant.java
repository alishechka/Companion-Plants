package org.example.model;

import java.util.Objects;

public class CompanionPlant {
    private String commonName;
    private String scientificName;
    private String helps;
    private String helpedBy;
    private String attracts;
    private String repelsOrDisrupts;
    private String avoid;
    private String comments;

    public CompanionPlant() {
    }

    public CompanionPlant(String commonName, String scientificName, String helps, String helpedBy, String attracts, String repelsOrDisrupts, String avoid, String comments) {
        this.commonName = commonName;
        this.scientificName = scientificName;
        this.helps = helps;
        this.helpedBy = helpedBy;
        this.attracts = attracts;
        this.repelsOrDisrupts = repelsOrDisrupts;
        this.avoid = avoid;
        this.comments = comments;
    }

    public String getCommonName() {
        return commonName;
    }

    public void setCommonName(String commonName) {
        this.commonName = commonName;
    }

    public String getScientificName() {
        return scientificName;
    }

    public void setScientificName(String scientificName) {
        this.scientificName = scientificName;
    }

    public String getHelps() {
        return helps;
    }

    public void setHelps(String helps) {
        this.helps = helps;
    }

    public String getHelpedBy() {
        return helpedBy;
    }

    public void setHelpedBy(String helpedBy) {
        this.helpedBy = helpedBy;
    }

    public String getAttracts() {
        return attracts;
    }

    public void setAttracts(String attracts) {
        this.attracts = attracts;
    }

    public String getRepelsOrDisrupts() {
        return repelsOrDisrupts;
    }

    public void setRepelsOrDisrupts(String repelsOrDisrupts) {
        this.repelsOrDisrupts = repelsOrDisrupts;
    }

    public String getAvoid() {
        return avoid;
    }

    public void setAvoid(String avoid) {
        this.avoid = avoid;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        CompanionPlant that = (CompanionPlant) o;

        if (!Objects.equals(commonName, that.commonName)) return false;
        if (!Objects.equals(scientificName, that.scientificName))
            return false;
        if (!Objects.equals(helps, that.helps)) return false;
        if (!Objects.equals(helpedBy, that.helpedBy)) return false;
        if (!Objects.equals(attracts, that.attracts)) return false;
        if (!Objects.equals(repelsOrDisrupts, that.repelsOrDisrupts))
            return false;
        if (!Objects.equals(avoid, that.avoid)) return false;
        return Objects.equals(comments, that.comments);
    }

    @Override
    public int hashCode() {
        int result = commonName != null ? commonName.hashCode() : 0;
        result = 31 * result + (scientificName != null ? scientificName.hashCode() : 0);
        result = 31 * result + (helps != null ? helps.hashCode() : 0);
        result = 31 * result + (helpedBy != null ? helpedBy.hashCode() : 0);
        result = 31 * result + (attracts != null ? attracts.hashCode() : 0);
        result = 31 * result + (repelsOrDisrupts != null ? repelsOrDisrupts.hashCode() : 0);
        result = 31 * result + (avoid != null ? avoid.hashCode() : 0);
        result = 31 * result + (comments != null ? comments.hashCode() : 0);
        return result;
    }

    @Override
    public String toString() {
        return "CompanionPlant{" +
                "commonName='" + commonName + '\'' +
                ", scientificName='" + scientificName + '\'' +
                ", helps='" + helps + '\'' +
                ", helpedBy='" + helpedBy + '\'' +
                ", attracts='" + attracts + '\'' +
                ", repelsOrDisrupts='" + repelsOrDisrupts + '\'' +
                ", avoid='" + avoid + '\'' +
                ", comments='" + comments + '\'' +
                '}';
    }
}

