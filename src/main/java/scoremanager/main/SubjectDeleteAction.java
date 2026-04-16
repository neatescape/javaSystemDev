package scoremanager.main;

import bean.School;
import bean.Subject;
import dao.SubjectDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tool.Action;


public class SubjectDeleteAction extends Action {
	public void execute(
			HttpServletRequest request, HttpServletResponse response
		) throws Exception {
			// cdを取得する
			String cd = request.getParameter("no");
			// SubjectDaoを実体化する
			SubjectDao sd = new SubjectDao();
			
			// Schoolを実体化する
			School school = new School();
			// Subjectの情報を取得する
			Subject subject = sd.get(cd, school);
			
			// subject_nameとsubject_cdをセットする
			request.setAttribute("subject_name", subject.getName());
			request.setAttribute("subject_cd", subject.getCd());
			
			request.getRequestDispatcher("subject_delete.jsp").forward(request, response);

	}
}