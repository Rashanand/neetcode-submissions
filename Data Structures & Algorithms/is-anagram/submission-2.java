class Solution {
    public boolean isAnagram(String s, String t) {
        if(!isValid(s, t)) {
            return false;
        }

        if(s == null && t == null) {
            return true;
        }

        Map<String, Long> sMap = collectToCounterMap(s);
        Map<String, Long> tMap = collectToCounterMap(t);

        String mismatch = sMap.entrySet().stream()
        .filter(e -> !(tMap.containsKey(e.getKey()) && e.getValue().equals( tMap.get(e.getKey())))).map(e -> e.getKey()).findFirst().orElse(null);

        return mismatch == null;
    }

    private boolean isValid(String s, String t) {
        return !((s == null && t != null) ||
            (s != null && t == null) ||
            s.length() != t.length());
    }

    private Map<String, Long> collectToCounterMap(String input) {
        return Arrays.stream(input.split(""))
                .collect(Collectors.groupingBy(java.util.function.Function.identity(), HashMap::new, Collectors.counting()));
    }
}
