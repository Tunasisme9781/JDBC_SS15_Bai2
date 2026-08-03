import java.util.ArrayList;

public class SubjectManager<T> {
    private ArrayList<T> subjects;

    public SubjectManager() {
        this.subjects = new ArrayList<>();
    }

    public void addSubject(T subject) {
        subjects.add(subject);
    }

    public boolean removeSubject(String code) {
        for (int i = 0; i < subjects.size(); i++) {
            T item = subjects.get(i);
            if (item instanceof Subject subject && subject.getCode().equalsIgnoreCase(code.trim())) {
                subjects.remove(i);
                return true;
            }
        }
        return false;
    }

    public void displaySubjects() {
        if (subjects.isEmpty()) {
            System.out.println("Danh sách môn học trống.");
            return;
        }

        printHeader();
        for (int i = 0; i < subjects.size(); i++) {
            System.out.println(subjects.get(i));
        }
    }

    public ArrayList<Subject> searchByName(String name) {
        ArrayList<Subject> result = new ArrayList<>();
        for (T item : subjects) {
            if (item instanceof Subject subject
                    && subject.getName().toLowerCase().contains(name.trim().toLowerCase())) {
                result.add(subject);
            }
        }
        return result;
    }

    public void filterByCredits(int minCredits) {
        ArrayList<Subject> result = new ArrayList<>();
        for (T item : subjects) {
            if (item instanceof Subject subject && subject.getCredits() > minCredits) {
                result.add(subject);
            }
        }

        if (result.isEmpty()) {
            System.out.println("Không có môn học nào có số tín chỉ > " + minCredits);
        } else {
            printHeader();
            for (int i = 0; i < result.size(); i++) {
                System.out.println(result.get(i));
            }
        }
    }

    public Subject findByCode(String code) {
        for (T item : subjects) {
            if (item instanceof Subject subject && subject.getCode().equalsIgnoreCase(code.trim())) {
                return subject;
            }
        }
        return null;
    }

    private void printHeader() {
        System.out.println(String.format("| %-8s | %-25s | %-8s | %-12s |",
                "Mã MH", "Tên môn học", "Tín chỉ", "Ngày bắt đầu"));
        System.out.println("|----------|---------------------------|----------|--------------|");
    }
}
