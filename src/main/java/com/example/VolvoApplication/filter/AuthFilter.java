//package com.example.VolvoApplication.filter;
//
//import com.example.VolvoApplication.utility.JwtUtil;
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import java.io.IOException;
//
//@Component
//public class AuthFilter extends OncePerRequestFilter {
//
//    @Autowired
//    JwtUtil jwtUtil;
//
//    @Autowired
//    UserDetailsService userDetailsService;
//
//    /**
//     * @param request
//     * @param response
//     * @param filterChain
//     * @throws ServletException
//     * @throws IOException
//     */
//    @Override
//    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
//
//        String authHeader = request.getHeader("Authorization");
//        String jwt = null;
//        String username = null;
//
//        if(authHeader!=null && authHeader.startsWith("Bearer ")){
//            jwt = authHeader.substring(7);
//            username = jwtUtil.extractUserName(jwt);
//        }
//
//        if(username != null && SecurityContextHolder.getContext().getAuthentication() == null){
//               var userDetails =  userDetailsService.loadUserByUsername(username);
//               if(jwtUtil.validateToken(jwt)){
//                   var authToken = new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
//                   authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
//                   SecurityContextHolder.getContext().setAuthentication(authToken);
//               }
//
//        }
//
//        filterChain.doFilter(request,response);
//    }
//}
