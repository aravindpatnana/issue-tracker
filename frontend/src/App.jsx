import { useState, useEffect } from 'react';
import './App.css';

function App() {
  const [token, setToken] = useState(localStorage.getItem('token'));
  const [issues, setIssues] = useState([]);
  const [loading, setLoading] = useState(false);
  const [activePage, setActivePage] = useState('Dashboard');
  const [error, setError] = useState('');
const [showCreateForm, setShowCreateForm] = useState(false);
const [newTitle, setNewTitle] = useState('');
const [newDescription, setNewDescription] = useState('');
const [newPriority, setNewPriority] = useState('MEDIUM');
const [createMessage, setCreateMessage] = useState('');
const [editingIssue, setEditingIssue] = useState(null);
const [editTitle, setEditTitle] = useState('');
const [editDescription, setEditDescription] = useState('');
const [editPriority, setEditPriority] = useState('MEDIUM');

  useEffect(() => {
    if (!token) return;

    const fetchIssues = async () => {
      setLoading(true);
      setError('');

      try {
        const response = await fetch('/api/issues?page=0&size=100', {
          headers: {
            Authorization: `Bearer ${token}`,
          },
        });

        if (!response.ok) {
          if (response.status === 401 || response.status === 403) {
            throw new Error('Session expired. Please log in again.');
          }
          throw new Error(`Unable to load issues. Status: ${response.status}`);
        }

        const data = await response.json();

        setIssues(Array.isArray(data) ? data : (data.content || []));
      } catch (err) {
        setError(err.message);
      } finally {
        setLoading(false);
      }
    };

    fetchIssues();
  }, [token]);
const handleDeleteIssue = async (id) => {
  const confirmDelete = window.confirm(
    'Are you sure you want to delete this issue?'
  );

  if (!confirmDelete) return;

  try {
    const response = await fetch(`/api/issues/${id}`, {
      method: 'DELETE',
      headers: {
        Authorization: `Bearer ${token}`,
      },
    });

    if (!response.ok) {
      throw new Error('Failed to delete issue.');
    }

    setIssues((previousIssues) =>
      previousIssues.filter((issue) => issue.id !== id)
    );
  } catch (err) {
    setError(err.message);
  }
};
const handleEditIssue = async (e) => {
  e.preventDefault();

  try {
    const response = await fetch(`/api/issues/${editingIssue.id}`, {
      method: 'PUT',
      headers: {
        'Content-Type': 'application/json',
        Authorization: `Bearer ${token}`,
      },
      body: JSON.stringify({
        title: editTitle,
        description: editDescription,
        status: editingIssue.status,
        priority: editPriority,
      }),
    });

    if (!response.ok) {
      throw new Error('Failed to update issue.');
    }

    const updatedIssue = await response.json();

    setIssues((previousIssues) =>
      previousIssues.map((issue) =>
        issue.id === updatedIssue.id ? updatedIssue : issue
      )
    );

    setEditingIssue(null);
  } catch (err) {
    setError(err.message);
  }
};

  const handleLogout = () => {
    localStorage.removeItem('token');
    setToken(null);
    setIssues([]);
  };
 

const handleCreateIssue = async (e) => {
  e.preventDefault();
  setCreateMessage('');

  try {
    const response = await fetch('/api/issues', {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
        Authorization: `Bearer ${token}`,
      },
      body: JSON.stringify({
        title: newTitle,
        description: newDescription,
        priority: newPriority,
      }),
    });

    if (!response.ok) {
      throw new Error('Failed to create issue. Please try again.');
    }

    const createdIssue = await response.json();

    setIssues((previousIssues) => [createdIssue, ...previousIssues]);
    setNewTitle('');
    setNewDescription('');
    setNewPriority('MEDIUM');
    setShowCreateForm(false);
    setCreateMessage('Issue created successfully!');
  } catch (err) {
    setCreateMessage(err.message);
  }
};


  const totalIssues = issues.length;
  const openIssues = issues.filter(
    issue => issue.status === 'OPEN'
  ).length;
  const inProgressIssues = issues.filter(
    issue => issue.status === 'IN_PROGRESS'
  ).length;
  const closedIssues = issues.filter(
    issue => issue.status === 'CLOSED'
  ).length;

  if (!token) {
    return (
      <div className="login-container">
        <form
          className="login-card"
          onSubmit={async (e) => {
            e.preventDefault();
            const username = e.target.username.value;
            const password = e.target.password.value;

            try {
              const response = await fetch('/api/auth/login', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({ username, password }),
              });

              const data = await response.json();

              if (!response.ok || !data.token) {
                throw new Error(data.message || 'Login failed');
              }

              localStorage.setItem('token', data.token);
              setToken(data.token);
            } catch (err) {
              setError(err.message);
            }
          }}
        >
          <h1>IssueTracker</h1>
          <h2>Login</h2>

          <label>Username</label>
          <input name="username" required />

          <label>Password</label>
          <input name="password" type="password" required />

          <button type="submit">Login</button>
          {error && <p>{error}</p>}
        </form>
      </div>
    );
  }

  return (
    <div className="app">
      <aside className="sidebar">
        <h2>IssueTracker</h2>
        <nav>
          <p
  className={activePage === 'Dashboard' ? 'active' : ''}
  onClick={() => setActivePage('Dashboard')}
>
  Dashboard
</p>
          <p
  className={activePage === 'My Issues' ? 'active' : ''}
  onClick={() => setActivePage('My Issues')}
>
  My Issues
</p>
          <p>Create Issue</p>
          <p onClick={handleLogout}>Logout</p>
        </nav>
      </aside>

      <main className="main">
        <header>
          <div>
            <h1>{activePage}</h1>
            <p>Welcome to your Issue Tracker!</p>
          </div>
          <button onClick={() => setShowCreateForm(true)}>
  + Create Issue
</button>
        </header>
{showCreateForm && (
  <form className="create-form" onSubmit={handleCreateIssue}>
    <h2>Create New Issue</h2>

    <label>Title</label>
    <input
      value={newTitle}
      onChange={(e) => setNewTitle(e.target.value)}
      required
    />

    <label>Description</label>
    <textarea
      value={newDescription}
      onChange={(e) => setNewDescription(e.target.value)}
    />

    <label>Priority</label>
    <select
      value={newPriority}
      onChange={(e) => setNewPriority(e.target.value)}
    >
      <option value="LOW">Low</option>
      <option value="MEDIUM">Medium</option>
      <option value="HIGH">High</option>
    </select>

    <button type="submit">Save Issue</button>
    <button type="button" onClick={() => setShowCreateForm(false)}>
      Cancel
    </button>

    {createMessage && <p>{createMessage}</p>}
  </form>
)}
{editingIssue && (
  <form className="create-form" onSubmit={handleEditIssue}>
    <h2>Edit Issue</h2>

    <label>Title</label>
    <input
      value={editTitle}
      onChange={(e) => setEditTitle(e.target.value)}
      required
    />

    <label>Description</label>
    <textarea
      value={editDescription}
      onChange={(e) => setEditDescription(e.target.value)}
    />

    <label>Priority</label>
    <select
      value={editPriority}
      onChange={(e) => setEditPriority(e.target.value)}
    >
      <option value="LOW">Low</option>
      <option value="MEDIUM">Medium</option>
      <option value="HIGH">High</option>
    </select>

    <button type="submit">Update Issue</button>

    <button
      type="button"
      onClick={() => setEditingIssue(null)}
    >
      Cancel
    </button>
  </form>
)}
        {loading && <p>Loading issues...</p>}
        {error && <p className="login-message">{error}</p>}

        {!loading && !error && (
          <>
            <section className="stats">
              <div className="stat-card">
                <h3>Total Issues</h3>
                <h2>{totalIssues}</h2>
              </div>

              <div className="stat-card">
                <h3>Open Issues</h3>
                <h2>{openIssues}</h2>
              </div>

              <div className="stat-card">
                <h3>In Progress</h3>
                <h2>{inProgressIssues}</h2>
              </div>

              <div className="stat-card">
                <h3>Closed Issues</h3>
                <h2>{closedIssues}</h2>
              </div>
            </section>

            <section className="issues">
              <h2>{activePage === 'My Issues' ? 'My Issues' : 'Recent Issues'}</h2>

              {issues.length === 0 ? (
                <p>No issues found.</p>
              ) : (
                issues.map(issue => (
                  <div className="issue-card" key={issue.id}>
                    <div>
  <h3>{issue.title}</h3>
  <p>{issue.description}</p>
<button
  onClick={() => {
    setEditingIssue(issue);
    setEditTitle(issue.title);
    setEditDescription(issue.description);
    setEditPriority(issue.priority);
  }}
>
  Edit
</button>
  <button onClick={() => handleDeleteIssue(issue.id)}>
    Delete
  </button>
</div>

                    <span className={
                      issue.status === 'OPEN'
                        ? 'open'
                        : issue.status === 'CLOSED'
                          ? 'closed'
                          : 'progress'
                    }>
                      {issue.status}
                    </span>
                  </div>
                ))
              )}
                        </section>
          </>
        )}

        <footer className="footer">
          <p>© 2026 IssueTracker. All rights reserved.</p>
          <p>Built with React and Spring Boot</p>
        </footer>
      </main>
    </div>
  );
}

export default App;