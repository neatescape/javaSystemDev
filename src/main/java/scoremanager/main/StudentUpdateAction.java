package scoremanager.main;

import java.util.List;

import bean.School;
import bean.Student;
import bean.Teacher;
import dao.ClassNumDao;
import dao.StudentDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tool.Action;

public class StudentUpdateAction extends Action {

    @Override
    public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {

        // パラメータ（学生番号）取得
        String no = req.getParameter("no");

        // ログイン中教師の学校を取得
        Teacher teacher = (Teacher) req.getSession().getAttribute("teacher");
        School school = teacher.getSchool();

        // 学生情報を取得
        StudentDao sdao = new StudentDao();
        Student student = sdao.get(no);

        // 取得できなかった場合（存在しない学生番号）
        if (student == null) {
            req.setAttribute("error", "指定された学生情報が存在しません。");
            req.getRequestDispatcher("StudentList.action").forward(req, res);
            return;
        }

        // クラス番号リストを取得（ログイン学校に紐づく）
        ClassNumDao cdao = new ClassNumDao();
        List<String> classList = cdao.filter(school);

        // 入学年度リスト（今年 ±10年）
        java.util.List<Integer> yearList = new java.util.ArrayList<>();
        int year = java.time.LocalDate.now().getYear();
        for (int i = -10; i <= 10; i++) {
            yearList.add(year + i);
        }

        // JSP に渡す
        req.setAttribute("student", student);
        req.setAttribute("classList", classList);
        req.setAttribute("yearList", yearList);

        // 更新画面へ遷移
        req.getRequestDispatcher("student_update.jsp").forward(req, res);
    }
}