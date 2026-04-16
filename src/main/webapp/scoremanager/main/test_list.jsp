<%-- 得点一覧 JSP --%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:import url="/common/base.jsp">
  <c:param name="title">
      得点管理システム
  </c:param>

  <c:param name="scripts"></c:param>

  <c:param name="content">
      <section class="me-4">

          <h2 class="h3 mb-3 fw-norma bg-secondary bg-opacity-10 py-2 px-4">
              成績管理
          </h2>

          <!-- 検索フォーム -->
          <form action="TestListExecute.action" method="post" class="px-4">

              <div class="row mb-3">
                  <div class="col">
                      <label>入学年度</label>
                      <select name="ent_year" class="form-select">
                          <option value="">選択してください</option>
                          <c:forEach var="y" items="${ent_year_set}">
                              <option value="${y}"
                                  <c:if test="${param.ent_year == y}">selected</c:if>>
                                  ${y}
                              </option>
                          </c:forEach>
                      </select>
                  </div>

                  <div class="col">
                      <label>クラス</label>
                      <select name="class_num" class="form-select">
                          <option value="">選択してください</option>
                          <c:forEach var="c" items="${class_num_set}">
                              <option value="${c}"
                                  <c:if test="${param.class_num == c}">selected</c:if>>
                                  ${c}
                              </option>
                          </c:forEach>
                      </select>
                  </div>

                  <div class="col">
                      <label>科目</label>
                      <select name="subject_cd" class="form-select">
                          <option value="">選択してください</option>
                          <c:forEach var="s" items="${subject_set}">
                              <option value="${s}"
                                  <c:if test="${param.subject_cd == s}">selected</c:if>>
                                  ${s}
                              </option>
                          </c:forEach>
                      </select>
                  </div>

                  <div class="col">
                      <label>回数</label>
                      <select name="num" class="form-select">
                          <option value="">選択してください</option>
                          <c:forEach var="n" items="${num_set}">
                              <option value="${n}"
                                  <c:if test="${param.num == n}">selected</c:if>>
                                  ${n}
                              </option>
                          </c:forEach>
                      </select>
                  </div>
              </div>

              <div class="text-end">
                  <button type="submit" class="btn btn-secondary">検索</button>
              </div>
          </form>

          <hr>

          <!-- 検索結果 -->
          <c:choose>
              <c:when test="${test_list.size() > 0}">
                  <div class="px-4">検索結果：${test_list.size()}件</div>

                  <table class="table table-hover mt-3">
                      <tr>
                          <th>科目名</th>
                          <th>科目コード</th>
                          <th>回数</th>
                          <th>点数</th>
                      </tr>

                      <c:forEach var="row" items="${test_list}">
                          <tr>
                              <td>${row.subjectName}</td>
                              <td>${row.subjectCd}</td>
                              <td>${row.num}</td>
                              <td>${row.point}</td>
                          </tr>
                      </c:forEach>
                  </table>
              </c:when>

              <c:otherwise>
                  <div class="px-4">該当するデータはありませんでした。</div>
              </c:otherwise>
          </c:choose>

      </section>
  </c:param>
</c:import>