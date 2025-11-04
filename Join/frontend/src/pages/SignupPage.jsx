import React, { useState } from "react";
import axios from "axios";

const SignupPage = () => {

    const [form, setForm] = useState({
        username: "",
        email: "",
        password:"",
        nickname:"",
    });

    const [message, setMessage] = useState("");
    const handleChange = (e) => {
        setForm({ ...form, [e.target.name]: e.target.value});
    };
    const handleSubmit = async (e) => {
        e.prventDefault();
        try {
            await axios.post("http://localhost:8080/api/auth/signup", form);
            setMessage("")
        } catch (err) {
            setMessage(err.response?.data?.message || "회원가입 실패");
        }
    };

    return (
        <div style={{ maxWidth: 400, margin: "50px auto"}}>
            <h2>회원가입</h2>
            <form onSubmit={handleSubmit}>
                <input name="username" placeholder="아이디" onChange={handleChange} required /><br/>
                <input name="email" placeholder="이메일" onChange={handleChange} required /><br/>
                <input type="password" name="password" placeholder="비밀번호" onChange={handleChange} required /><br/>
                <input name="nickname" placeholder="닉네임" onChange={handleChange} required /><br/>
                <button type="submit">가입하기</button>
            </form>
            <p>{message}</p>
        </div>
    );
};

export default SignupPage;