package Lab2.Bai1;

public class SinhVien {

    private String id;
    private String name;
    private LoaiSinhVien type;

    public SinhVien(String id, String name, LoaiSinhVien type) {
        this.id = id;
        this.name = name;
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LoaiSinhVien getType() {
        return type;
    }

    public void setType(LoaiSinhVien type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + type;
    }
}
