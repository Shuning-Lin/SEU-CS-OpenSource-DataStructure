#include<iostream>
#include<vector>
#include<limits>
#include<sstream>
#include<queue>
using namespace std;

int n,m;
vector<vector<bool>> explored;
class node
{
public:
    node(int a,int b,int c):x(a),y(b),step(c)
    {
        //empty body
    }
    int x;
    int y;
    int step;
};

int main()
{
    int T;cin>>T;
    for(int i=0;i<T;i++)
    {
        cin>>n>>m;
        explored.assign(n,vector<bool>(m,true));
        cin.ignore(numeric_limits<streamsize>::max(), '\n');
        vector<vector<char>> maze(n,vector<char>(m));
        int x,y;
        for(int i=0;i<n;i++)
        {
            string str;cin>>str;
            istringstream istr(str);
            for(int j=0;j<m;j++)
            {
                char temp;istr>>temp;
                maze[i][j]=temp;
                if(temp=='S')
                {
                    x=i;
                    y=j;
                }
            }
        }
        queue<node> q;
        // 每步代价相同，第一次入队就确定了最短步数。起点也应在入队时标记为已访问（false）。
        q.push(node(x,y,0));
        bool flag=false;
        int step=-1;
        while(!q.empty() and !flag)
        {   
            int x=q.front().x;
            int y=q.front().y;
            int steps=q.front().step;
            q.pop();
            
            if(maze[x][y]=='G')
            {
                step=steps;
                flag=true;
                break;
            }
            // 缺陷：出队后才判断墙壁，多个相邻格子可能把同一堵墙反复入队。应在入队前排除墙壁。
            if(maze[x][y]=='#')
                continue;

            // 缺陷：出队才标记，两个同层格子就可能在公共邻格出队前，分别把它加入队列。
            // 重复入队的副本还会继续扩展，可能超时或耗尽内存。应在邻格入队时就标记为 false。
            // 例如 10×10 空迷宫从左上走到右下，这里共入队 184755 次，入队时标记只需 100 次。
            explored[x][y]=false;
            // 四个方向分开判断，补充墙壁检查和访问标记时容易漏改。用方向数组可以共用一套判断。
            if(x>0 and explored[x-1][y])
                q.push(node(x-1,y,steps+1));
            if(x<n-1 and explored[x+1][y])
                q.push(node(x+1,y,steps+1));
            if(y>0 and explored[x][y-1])
                q.push(node(x,y-1,steps+1));
            if(y<m-1 and explored[x][y+1])
                q.push(node(x,y+1,steps+1));
        }
        cout<<step<<'\n';
    }
    return 0;
}
//程序评价由Factory编程助手Droid,使用OpenAI GPT-6.3 Astra(Max) 完成
