package Auth;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/AuthServlet")
public class AuthServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public AuthServlet() {
        super();
    }
    
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		//get String from html
		String username = request.getParameter("username");
		String pass1 = request.getParameter("pass1");
		String pass2 = request.getParameter("pass2");
		
		//create bean object
		UserBean userBean = new UserBean();
		userBean.setUsername(username);
		userBean.setPassword(pass1);
		
		//create DAO object
		DAO dao = new DAO();
		
		//==========================
		//       signup.html      //
		//==========================
		if("signup".equals(request.getParameter("action"))) {
			//pass1 == pass2
			if(pass1.equals(pass2)) {
				//check if already exist or not
				boolean exist = dao.alreadyExist(username);
				if(!exist) {
					//insert into database
					boolean insertData = dao.insertData(userBean);
					if(insertData)
						request.setAttribute("status", "Welcome "+username+"! You just registered your account..");
					else
						request.setAttribute("status", "Welcome "+username+"! You just registered your account..");
				}else {
					request.setAttribute("status", "Username is already exist..Please try another username..");
				}
			}else {
				request.setAttribute("status", "Wrong password confirmation..try again!");
			}
			
			//send to jsp
			request.getRequestDispatcher("status.jsp").forward(request, response);
		}
		
		//==========================
		//       signin.html      //
		//==========================
		else{
			//check username & password
			boolean valid = dao.checkValid(username, pass1);
			if(valid) {
				response.sendRedirect("mainPage.html");
			}
			else {
				request.setAttribute("status", "Wrong username or password..try again!");
				request.getRequestDispatcher("status.jsp").forward(request, response);
			}
		}
	}

}
