class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        Set<Integer> vis = new HashSet<>();
        visit(0, rooms, vis);

        return vis.size() == rooms.size();
    }

    private void visit(int index, List<List<Integer>> rooms, Set<Integer> vis) {
        if (index >= rooms.size()) return;

        vis.add(index);

        for (int room : rooms.get(index)) {
            if (!vis.contains(room)) {
                visit(room, rooms, vis);
            }
        }
    }
}