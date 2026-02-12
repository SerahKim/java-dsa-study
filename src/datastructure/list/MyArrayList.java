package datastructure.list;

public class MyArrayList<E> {

    // 기본 초기 용량
    private static final int DEFAULT_CAPACITY = 16;

    // 실제 데이터를 저장하는 배열
    private Object[] elements;

    // 현재 저장된 원소의 개수
    private int size;

    // 생성자
    public MyArrayList() {
        this.elements = new Object[DEFAULT_CAPACITY];
        this.size = 0;
    }

    public MyArrayList(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Illegal Capacity: " + capacity);
        }
        this.elements = new Object[capacity];
        this.size = 0;
    }

    /* 추가 메서드 */
    // 리스트 맨 뒤에 추가
    public void add(E e) {
        // 배열이 가득 찬 경우, 기존 요소를 유지한 채 용량을 확장한다.
        // add는 항상 공간 확보 후 size를 증가시키므로
        // size > elements.length 상태는 정상 흐름에서는 발생하지 않는다.
        if (size == elements.length) {
            ensureCapacity();
        }

        // 기존 배열에 해당 요소 추가
        elements[size] = e;

        // 저장된 원소의 개수 증가 처리
        size++;
    }

    private void ensureCapacity() {
        // 기존 용량의 두 배 크기를 가진 새 배열 생성
        Object[] newElements = new Object[elements.length * 2];

        // 실제 저장된 원소(size)까지만 복사
        for (int i = 0; i < size; i++) {
            newElements[i] = elements[i];
        }

        // 내부 배열 참조를 새 배열로 교체
        elements = newElements;
    }

}