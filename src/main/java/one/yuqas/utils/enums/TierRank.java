package one.yuqas.utils.enums;

public enum TierRank {
    RANK_1("LT1", "HT1", 0xff0002),
    RANK_2("LT2", "HT2", 0x9200cc),
    RANK_3("LT3", "HT3", 0x00a6ff),
    RANK_4("LT4", "HT4", 0x00cc17),
    RANK_5("LT5", "HT5", 0xccc500);

    private final String ltName;
    private final String htName;
    private final int color;

    TierRank(String ltName, String htName, int color) {
        this.ltName = ltName;
        this.htName = htName;
        this.color = color;
    }

    public int getColor() {
        return this.color;
    }

    public static TierRank fromName(String tierName) {
        String name = tierName == null ? "" : tierName.toUpperCase();
        for (TierRank rank : values()) {
            if (rank.ltName.equals(name) || rank.htName.equals(name)) {
                return rank;
            }
        }
        return RANK_5;
    }
}
