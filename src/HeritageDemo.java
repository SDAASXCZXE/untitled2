// 文件名: HeritageDemo.java
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/** 枚举：遗产类别 */
enum Category { ARCHITECTURE, DOCUMENT, ARTWORK, INTANGIBLE }

/** 枚举：保存状态 */
enum PreservationState { EXCELLENT, GOOD, FAIR, POOR }

/** 接口：统一操作规范 */
interface HeritageOperations {
    /** 计算保护等级（1-100，越高优先级越高） */
    int calculateProtectionLevel();
    /** 返回详细信息字符串 */
    String displayDetails();
    /** 评估保存状态 */
    PreservationState assessPreservation();
}

/** 抽象基类：公共属性与封装，setter 中做校验 */
abstract class CulturalHeritage implements HeritageOperations {
    private String id;         // 唯一编号，必须非空且符合格式（示例）
    private String name;       // 名称，非空
    private Category category; // 类别，非空
    private String location;   // 位置
    private Integer year;      // 年代，可为空
    private String description;

    public CulturalHeritage(String id, String name, Category category) {
        setId(id);
        setName(name);
        setCategory(category);
    }

    public String getId() { return id; }
    public final void setId(String id) {
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("id 不能为空");
        if (!id.matches("[A-Z]{2}-\\d{4}")) { // 示例格式：YN-0001
            // 只是示例校验规则，可调整或去掉
            throw new IllegalArgumentException("id 格式不合法，应为 XX-0000 类似格式");
        }
        this.id = id;
    }

    public String getName() { return name; }
    public final void setName(String name) {
        if (name == null || name.trim().length() < 2) throw new IllegalArgumentException("name 过短");
        this.name = name.trim();
    }

    public Category getCategory() { return category; }
    public final void setCategory(Category category) {
        if (category == null) throw new IllegalArgumentException("category 不能为空");
        this.category = category;
    }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = (location == null ? "" : location.trim()); }

    public Integer getYear() { return year; }
    public void setYear(Integer year) {
        if (year != null && (year < -3000 || year > 2100)) throw new IllegalArgumentException("year 不在合理范围");
        this.year = year;
    }

    public String getDescription() { return description; }
    public void setDescription(String desc) { this.description = (desc == null ? "" : desc.trim()); }

    // 模板方法（部分实现可以在基类提供）
    @Override
    public String displayDetails() {
        StringBuilder sb = new StringBuilder();
        sb.append("编号: ").append(id).append("\n");
        sb.append("名称: ").append(name).append("\n");
        sb.append("类别: ").append(category).append("\n");
        sb.append("位置: ").append(location).append("\n");
        sb.append("年代: ").append(year == null ? "未知" : year).append("\n");
        sb.append("描述: ").append(description).append("\n");
        return sb.toString();
    }

    // 子类必须实现以下两个方法
    @Override public abstract int calculateProtectionLevel();
    @Override public abstract PreservationState assessPreservation();
}

/** 建筑遗产子类 */
class ArchitecturalHeritage extends CulturalHeritage {
    private String architecturalStyle;
    private String material;
    private int structuralCondition; // 1-10, 分数越高越好

    public ArchitecturalHeritage(String id, String name) {
        super(id, name, Category.ARCHITECTURE);
    }

    public String getArchitecturalStyle() { return architecturalStyle; }
    public void setArchitecturalStyle(String architecturalStyle) { this.architecturalStyle = architecturalStyle; }

    public String getMaterial() { return material; }
    public void setMaterial(String material) { this.material = material; }

    public int getStructuralCondition() { return structuralCondition; }
    public void setStructuralCondition(int structuralCondition) {
        if (structuralCondition < 1 || structuralCondition > 10) throw new IllegalArgumentException("structuralCondition 必须 1-10");
        this.structuralCondition = structuralCondition;
    }

    @Override
    public int calculateProtectionLevel() {
        int base = 50;
        // 年代越久远（year 小）优先级升高
        Integer y = getYear();
        if (y != null) {
            int ageBonus = Math.max(0, (2025 - y) / 50); // 每 50 年 +1
            base += ageBonus * 5;
        }
        // 结构状况越差，保护优先度应升高（需要保护）
        base += (10 - structuralCondition) * 3;
        // 材质脆弱的加分示例
        if (material != null && material.toLowerCase().contains("木")) base += 5;
        return Math.min(100, base);
    }

    @Override
    public PreservationState assessPreservation() {
        if (structuralCondition >= 8) return PreservationState.EXCELLENT;
        if (structuralCondition >= 6) return PreservationState.GOOD;
        if (structuralCondition >= 4) return PreservationState.FAIR;
        return PreservationState.POOR;
    }

    @Override
    public String displayDetails() {
        StringBuilder sb = new StringBuilder(super.displayDetails());
        sb.append("建筑风格: ").append(architecturalStyle).append("\n");
        sb.append("材料: ").append(material).append("\n");
        sb.append("结构状况(1-10): ").append(structuralCondition).append("\n");
        sb.append("保护级别评分: ").append(calculateProtectionLevel()).append("\n");
        sb.append("保存状态: ").append(assessPreservation()).append("\n");
        return sb.toString();
    }
}

/** 文献遗产子类 */
class DocumentHeritage extends CulturalHeritage {
    private String author;
    private int pages;
    private String language;
    private PreservationState preservationState;

    public DocumentHeritage(String id, String name) {
        super(id, name, Category.DOCUMENT);
    }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public int getPages() { return pages; }
    public void setPages(int pages) {
        if (pages < 0) throw new IllegalArgumentException("pages 不能为负数");
        this.pages = pages;
    }

    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }

    public PreservationState getPreservationState() { return preservationState; }
    public void setPreservationState(PreservationState preservationState) { this.preservationState = preservationState; }

    @Override
    public int calculateProtectionLevel() {
        int base = 40;
        // 页数越多的文献通常重要性越大（示例）
        base += Math.min(30, pages / 10);
        if (preservationState == PreservationState.POOR) base += 15;
        Integer y = getYear();
        if (y != null && y < 1900) base += 10;
        return Math.min(100, base);
    }

    @Override
    public PreservationState assessPreservation() {
        return preservationState == null ? PreservationState.FAIR : preservationState;
    }

    @Override
    public String displayDetails() {
        StringBuilder sb = new StringBuilder(super.displayDetails());
        sb.append("作者: ").append(author).append("\n");
        sb.append("页数: ").append(pages).append("\n");
        sb.append("语言: ").append(language).append("\n");
        sb.append("保存状态: ").append(assessPreservation()).append("\n");
        sb.append("保护级别评分: ").append(calculateProtectionLevel()).append("\n");
        return sb.toString();
    }
}

/** 艺术品遗产子类 */
class ArtworkHeritage extends CulturalHeritage {
    private String artist;
    private String medium;
    private double estimatedValue; // 估值（可选）

    public ArtworkHeritage(String id, String name) {
        super(id, name, Category.ARTWORK);
    }

    public String getArtist() { return artist; }
    public void setArtist(String artist) { this.artist = artist; }

    public String getMedium() { return medium; }
    public void setMedium(String medium) { this.medium = medium; }

    public double getEstimatedValue() { return estimatedValue; }
    public void setEstimatedValue(double estimatedValue) {
        if (estimatedValue < 0) throw new IllegalArgumentException("estimatedValue 不能为负");
        this.estimatedValue = estimatedValue;
    }

    @Override
    public int calculateProtectionLevel() {
        int base = 45;
        base += (int) Math.min(30, estimatedValue / 10000);
        Integer y = getYear();
        if (y != null && y < 1800) base += 10;
        return Math.min(100, base);
    }

    @Override
    public PreservationState assessPreservation() {
        // 简单示例：用保护等级决定
        int score = calculateProtectionLevel();
        if (score >= 80) return PreservationState.EXCELLENT;
        if (score >= 60) return PreservationState.GOOD;
        if (score >= 40) return PreservationState.FAIR;
        return PreservationState.POOR;
    }

    @Override
    public String displayDetails() {
        StringBuilder sb = new StringBuilder(super.displayDetails());
        sb.append("艺术家: ").append(artist).append("\n");
        sb.append("材质/媒介: ").append(medium).append("\n");
        sb.append("估值: ").append(estimatedValue).append("\n");
        sb.append("保护级别评分: ").append(calculateProtectionLevel()).append("\n");
        sb.append("保存状态: ").append(assessPreservation()).append("\n");
        return sb.toString();
    }
}

/** 仓库类：管理遗产对象（示例实现：线程安全 Map） */
class HeritageRepository {
    private final Map<String, CulturalHeritage> map = new ConcurrentHashMap<>();

    public void add(CulturalHeritage h) {
        Objects.requireNonNull(h, "heritage 不能为空");
        if (map.putIfAbsent(h.getId(), h) != null) throw new IllegalArgumentException("id 已存在: " + h.getId());
    }

    public void update(CulturalHeritage h) {
        Objects.requireNonNull(h);
        if (!map.containsKey(h.getId())) throw new NoSuchElementException("找不到 id: " + h.getId());
        map.put(h.getId(), h);
    }

    public CulturalHeritage get(String id) { return map.get(id); }

    public List<CulturalHeritage> listAll() { return new ArrayList<>(map.values()); }

    public List<CulturalHeritage> searchByName(String keyword) {
        List<CulturalHeritage> res = new ArrayList<>();
        for (CulturalHeritage h : map.values()) {
            if (h.getName().toLowerCase().contains(keyword.toLowerCase())) res.add(h);
        }
        return res;
    }

    public void remove(String id) { map.remove(id); }
}

/** 示范主方法：演示多态调用 */
public class HeritageDemo {
    public static void main(String[] args) {
        HeritageRepository repo = new HeritageRepository();

        ArchitecturalHeritage a = new ArchitecturalHeritage("HY-0001", "黄河古桥");
        a.setArchitecturalStyle("明代桥梁");
        a.setMaterial("石、木");
        a.setYear(1680);
        a.setStructuralCondition(5);
        a.setLocation("河南某县");

        DocumentHeritage d = new DocumentHeritage("HY-0002", "清代奏折");
        d.setAuthor("某奏官");
        d.setPages(120);
        d.setYear(1820);
        d.setPreservationState(PreservationState.FAIR);

        ArtworkHeritage art = new ArtworkHeritage("HY-0003", "古代陶罐");
        art.setArtist("佚名");
        art.setMedium("陶瓷");
        art.setEstimatedValue(50000);
        art.setYear(1400);

        repo.add(a); repo.add(d); repo.add(art);

        // 多态遍历：系统只知道 CulturalHeritage 类型，但每个对象使用自己的实现
        for (CulturalHeritage h : repo.listAll()) {
            System.out.println("-------------");
            System.out.println(h.displayDetails());
        }

        // 搜索示例
        System.out.println("搜索包含 '古' 的：");
        for (CulturalHeritage h : repo.searchByName("古")) {
            System.out.println(h.getId() + " - " + h.getName());
        }
    }
}
