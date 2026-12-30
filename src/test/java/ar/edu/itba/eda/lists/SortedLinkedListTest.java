package ar.edu.itba.eda.lists;

class SortedLinkedListTest extends SortedListServiceTest {

    @Override
    protected SortedListService<Integer> factory() {
        return new SortedLinkedList<>();
    }
}
