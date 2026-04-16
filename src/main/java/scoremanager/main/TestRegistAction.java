package scoremanager.main;

import java.util.ArrayList;
import java.util.List;

import bean.School;
import bean.Teacher;
import bean.Test;
import dao.ClassNumDao;
import dao.SubjectDao;
import dao.TestDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tool.Action;

public class TestRegistAction extends Action {

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) throws Exception {

        // ログインユーザ取得
        Teacher teacher = (Teacher) request.getSession().getAttribute("user");

        // ログインしていない場合の仮ユーザ（あなたの StudentListAction と同じ）
        if (teacher == null) {
            teacher = new Teacher();
            School school = new School();
            school.setCd("tes");
            school.setName("tes");
            teacher.setSchool(school);
        }

        School school = teacher.getSchool();

        // ① 初期表示 or ② 登録処理 の分岐
        String submit = request.getParameter("submit");

        if (submit == null) {
            // ① 初期表示
            return init(request, school);
        } else {
            // ② 登録処理
            return regist(request, school);
        }
    }

    // 初期表示
    private String init(HttpServletRequest request, School school) throws Exception {

        // 年度リスト作成（現在年から10年前まで）
        List<Integer> yearSet = new ArrayList<>();
        int year = java.time.LocalDate.now().getYear();
        for (int i = year - 10; i <= year; i++) {
            yearSet.add(i);
        }

        // クラス番号リスト
        ClassNumDao cDao = new ClassNumDao();
        List<Integer> classNumSet = cDao.filter(school);

        // 科目リスト
        SubjectDao sDao = new SubjectDao();
        request.setAttribute("subjectSet", sDao.filter(school));

        request.setAttribute("yearSet", yearSet);
        request.setAttribute("classNumSet", classNumSet);

        return "test_registration.jsp";
    }

    // 登録処理
    private String regist(HttpServletRequest request, School school) throws Exception {

        // 入力値取得
        int academicYear = Integer.parseInt(request.getParameter("academic_year"));
        int classNum = Integer.parseInt(request.getParameter("class_num"));
        String subjectCd = request.getParameter("subject_cd");
        int times = Integer.parseInt(request.getParameter("times"));

        // Test オブジェクト作成
        Test test = new Test();
        test.setSchoolCd(school.getCd());
        test.setAcademicYear(academicYear);
        test.setClassNum(classNum);
        test.setSubjectCd(subjectCd);
        test.setTimes(times);

        // test_cd の生成（例：年度 + クラス + 科目 + 回数）
        String testCd = academicYear + "-" + classNum + "-" + subjectCd + "-" + times;
        test.setTestCd(testCd);

        // 保存
        TestDao tDao = new TestDao();
        tDao.save(test);

        // 完了メッセージ
        request.setAttribute("message", "登録が完了しました。");

        // 再表示（初期表示と同じ処理）
        return init(request, school);
    }
}