package pojo;

import java.util.List;

public class PostRequestBody {

    private String name;
    private String job;
    private List<String> langauges;
    private String updatedAt;
    private String id;
    private String createdAt;

    private List<cityRequest> city;


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getJob() {
        return job;
    }

    public void setJob(String job) {
        this.job = job;
    }

    public List<String> getLangauges() {
        return langauges;
    }

    public void setLangauges(List<String> langauges) {
        this.langauges = langauges;
    }

    public List<cityRequest> getCity() {
        return city;
    }

    public void setCity(List<cityRequest> city) {
        this.city = city;
    }


    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }
}
