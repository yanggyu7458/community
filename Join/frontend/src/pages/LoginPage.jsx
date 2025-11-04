import React, { useState } from "react";
import axios from "axios";
import { useNavigate, Link } from "react-router-dom";

function LoginPage() {
    const navigate = useNavigate();
    const [form, setForm] = useState({ id: "", password: ""});
    const [error, setError] = useState("");

    const handleChange = (e) => {
        setForm({ ...form, [e.target.name]: e.target.value});
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        setError("");
    
        try {
            const res = await axios.post("http://localhost:8080/api/login", form,  {
                withCredentials: true,
            });

            if (res.state === 200) {
                alert("횐영합니다.");
                navigate("/");
            }
        } catch (err) {
            setError("아이디 또는 비밀번호가 올바르지 않습니다.");
        }  
    };

    return (
        <div className="login-container">
            <h2>로그인</h2>
            <form onSubmit={handleSubmit}>
                <label htmlFor="id">아이디</label>
                <input 
                    type="text" 
                    name="id"
                    value={form.id}
                    onChange={handleChange}
                    placeholder="아이디를 입력해주세요"
                    required
                />

                <label htmlFor="password">비밀번호</label>
                <input 
                    type="password" 
                    name="password"
                    value={form.password}
                    onChange={handleChange}
                    placeholder="비밀번호를 입력해주세요"
                    required
                />

                <button type="submit">로그인</button>

                {error && <p className="error">{error}</p>}
            </form>

            <div className="links">
                <Link to="/find-account">아이디 / 비밀번호 찾기</Link>
                <span> | </span>
                <Link to="signup">회원가입</Link>
            </div>
        </div>
    );
}

export default LoginPage;

