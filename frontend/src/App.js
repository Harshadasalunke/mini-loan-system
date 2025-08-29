
import React, { useState, useEffect } from 'react';

function App() {
  // Initialize userId as number
  const [username, setUsername] = useState('');
  const [password, setPassword] = useState('');
  const [userId, setUserId] = useState(
    localStorage.getItem('userId') ? parseInt(localStorage.getItem('userId')) : null
  );
  const [token, setToken] = useState(localStorage.getItem('token') || null);
  const [loans, setLoans] = useState([]);
  const [loanForm, setLoanForm] = useState({ principal: '', interestRate: '', tenureMonths: '' });
  const [payAmount, setPayAmount] = useState('');

  // Register user
  async function register() {
    const res = await fetch('http://localhost:8080/api/auth/register', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ username, password, email: username + '@mail.com' }),
    });
    const data = await res.json();
    alert('Registered id: ' + data.id);
  }

  // Login user
  async function login() {
    const res = await fetch('http://localhost:8080/api/auth/login', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ username, password }),
    });

    if (res.status === 200) {
      const tok = await res.text();
      setToken(tok);
      localStorage.setItem('token', tok);

      // Decode JWT to get userId
      try {
        const payload = JSON.parse(atob(tok.split('.')[1]));
        const uid = payload.userId ? parseInt(payload.userId) : null;
        setUserId(uid);
        if (uid) localStorage.setItem('userId', uid);
      } catch (e) {
        console.error('Invalid token', e);
        setToken(null);
        setUserId(null);
        localStorage.removeItem('token');
        localStorage.removeItem('userId');
      }

      alert('Logged in');
    } else {
      alert('Login failed');
    }
  }

  // Create loan
  async function createLoan() {
    if (!token || !userId) return alert('Login first');

    const body = {
      userId,
      principal: parseFloat(loanForm.principal),
      interestRate: parseFloat(loanForm.interestRate),
      tenureMonths: parseInt(loanForm.tenureMonths),
    };

    const res = await fetch('http://localhost:8080/api/loans', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json', 'Authorization': 'Bearer ' + token },
      body: JSON.stringify(body),
    });

    if (res.ok) {
      const data = await res.json();
      alert('Loan created id: ' + data.id);
      fetchLoans();
    } else {
      const txt = await res.text();
      alert('Loan creation failed: ' + txt);
    }
  }

  // Fetch loans
  async function fetchLoans() {
    if (!token || !userId) return;

    const res = await fetch(`http://localhost:8080/api/loans/summary/${userId}`, {
      headers: { 'Authorization': 'Bearer ' + token },
    });

    if (res.status === 200) {
      const arr = await res.json();
      setLoans(arr);
    } else if (res.status === 403 || res.status === 400) {
      // Invalid session or token
      setToken(null);
      setUserId(null);
      localStorage.removeItem('token');
      localStorage.removeItem('userId');
      alert('Session expired or invalid. Please login again.');
    } else {
      alert('Could not fetch loans');
    }
  }

  // Pay EMI
  async function payEmi(loanId) {
    if (!token) return alert('Login first');

    const amt = parseFloat(payAmount);
    if (!amt || amt <= 0) return alert('Enter valid amount');

    const res = await fetch(`http://localhost:8080/api/payments/${loanId}`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json', 'Authorization': 'Bearer ' + token },
      body: JSON.stringify({ amount: amt }),
    });

    if (res.status === 200) {
      alert('Payment success');
      setPayAmount('');
      fetchLoans();
    } else {
      const txt = await res.text();
      alert('Payment failed: ' + txt);
    }
  }

  // Fetch loans on page load if logged in
  useEffect(() => {
    if (userId && token) fetchLoans();
  }, [userId, token]);

  return (
    <div style={{ padding: 20 }}>
      <h2>Welcome to Mini Loan System</h2>

      {/* Auth */}
      <div>
        <input placeholder="username" value={username} onChange={(e) => setUsername(e.target.value)} />
        <input placeholder="password" type="password" value={password} onChange={(e) => setPassword(e.target.value)} />
        <button onClick={register}>Register</button>
        <button onClick={login}>Login</button>
      </div>

      {/* Create Loan */}
      <div style={{ marginTop: 20 }}>
        <h3>Create Loan</h3>
        <input
          placeholder="principal"
          value={loanForm.principal}
          onChange={(e) => setLoanForm({ ...loanForm, principal: e.target.value })}
        />
        <input
          placeholder="interestRate"
          value={loanForm.interestRate}
          onChange={(e) => setLoanForm({ ...loanForm, interestRate: e.target.value })}
        />
        <input
          placeholder="tenureMonths"
          value={loanForm.tenureMonths}
          onChange={(e) => setLoanForm({ ...loanForm, tenureMonths: e.target.value })}
        />
        <button onClick={createLoan}>Create Loan</button>
      </div>

      {/* Loans */}
      <div style={{ marginTop: 20 }}>
        <h3>Loans</h3>
        <button onClick={fetchLoans}>Refresh</button>
        {loans.length === 0 && <p>No loans</p>}
        {loans.map((l) => (
          <div key={l.id} style={{ border: '1px solid #ccc', padding: 10, marginTop: 10 }}>
            <div>ID: {l.id}</div>
            <div>Principal: {l.principal}</div>
            <div>Interest Rate: {l.interestRate}</div>
            <div>Tenure: {l.tenureMonths} months</div>
            <div>Interest Amount: {l.interestAmount}</div>
            <div>Total Amount: {l.totalAmount}</div>
            <div>EMI Amount: {l.emiAmount}</div>
            <div>Remaining: {l.remainingAmount}</div>
            <input
              placeholder="pay amount"
              value={payAmount}
              onChange={(e) => setPayAmount(e.target.value)}
            />
            <button onClick={() => payEmi(l.id)}>Pay EMI</button>
          </div>
        ))}
      </div>
    </div>
  );
}

export default App;
