package sec03.ex01;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;



@WebServlet("/notice.do")	
public class NoticeController extends HttpServlet
	{
		private static final long serialVersionUID = 1L;
		NoticeDAO noticeDAO;
		
		public void init() throws ServletException
		{ 
		  noticeDAO = new NoticeDAO();
		}
		
	
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *  response)
	 */
      protected void doGet(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException 
     { 
	  doHandle(request, response);
     }
  /**
   * @see HttpServlet#doPost(HttpServletRequest requset, HttpServletResponse
   *      response)
   */
      protected void doPost(HttpServletRequest request, HttpServletResponse response)
      throws ServletException,IOException
      {
	   doHandle(request, response);
      }
      
       private void doHandle(HttpServletRequest request, HttpServletResponse response)
       throws ServletException,IOException
     { 
	  request.setCharacterEncoding("utf-8");
	  response.setContentType("text/html;charset=utf-8");
	  List<NoticeVO> noticesList = noticeDAO.listNotice();
	  request.setAttribute("noticesList", noticesList);
	  RequestDispatcher dispatch = request.getRequestDispatcher("/test04/listNotice.jsp");
	  dispatch.forward(request,  response);
	  
  }
}  