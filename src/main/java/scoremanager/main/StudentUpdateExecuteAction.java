package scoremanager.main;

import bean.School;
import bean.Student;
import bean.Teacher;
import dao.StudentDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tool.Action;

public class StudentUpdateExecuteAction extends Action {

    @Override
    public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {

        // パラメータ取得
        String no = req.getParameter("no");
        String name = req.getParameter("name");
        int entYear = Integer.parseInt(req.getParameter("entYear"));
        String classNum = req.getParameter("classNum");
        boolean isAttend = req.getParameter("isAttend") != null;

        // ログイン中教師の学校を取得
        Teacher teacher = (Teacher) req.getSession().getAttribute("teacher");
        School school = teacher.getSchool();

        // Student インスタンス生成（更新用）
        Student student = new Student();
        student.setNo(no);
        student.setName(name);
        student.setEntYear(entYear);
        student.setClassNum(classNum);
        student.setAttend(isAttend);
        student.setSchool(school);

        // DAO を使って更新処理
        StudentDao dao = new StudentDao();
        boolean result = dao.save(student);   // save が INSERT/UPDATE 両対応

        // 結果に応じて画面遷移
        if (result) {
            req.setAttribute("message", "学生情報を更新しました。");
            req.getRequestDispatcher("student_update_done.jsp").forward(req, res);
        } else {
            req.setAttribute("error", "更新に失敗しました。");
            req.setAttribute("student", student);
            req.getRequestDispatcher("student_update.jsp").forward(req, res);
        }
    }
}